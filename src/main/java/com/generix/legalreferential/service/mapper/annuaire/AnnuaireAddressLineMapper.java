package com.generix.legalreferential.service.mapper.annuaire;

import static com.generix.legalreferential.shared.Constants.SIREN;
import static com.generix.legalreferential.shared.Constants.SIRET;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.Nature;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.PlatformService;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireCodeRoutageDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.AddressLineDtoFields;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireCodeRoutageFields;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuairePlatformFields;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireSirenFields;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireSiretFields;
import com.generix.legalreferential.service.dto.custom.flux14.Flux14InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14AdresseLigneDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.HistorisationResponse;
import java.lang.reflect.Field;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AnnuaireAddressLineMapper {

    private final AnnuaireSiretMapper annuaireSiretMapper;
    private final AnnuaireSirenMapper annuaireSirenMapper;
    private final AnnuairePlatformMapper annuairePlatformMapper;

    private final SiretService siretService;
    private final Logger log = LoggerFactory.getLogger(AnnuaireAddressLineMapper.class);
    private static final String DATE_PATTERN = "yyyy-MM-dd";

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);
    private SirenService sirenService;

    private RoutingCodeService routingCodeService;

    private PlatformService platformService;

    public AnnuaireAddressLineMapper(
        AnnuaireSiretMapper annuaireSiretMapper,
        AnnuaireSirenMapper annuaireSirenMapper,
        AnnuairePlatformMapper annuairePlatformMapper,
        SiretService siretService,
        SirenService sirenService,
        RoutingCodeService routingCodeService,
        PlatformService platformService
    ) {
        this.annuaireSiretMapper = annuaireSiretMapper;
        this.annuaireSirenMapper = annuaireSirenMapper;
        this.annuairePlatformMapper = annuairePlatformMapper;
        this.siretService = siretService;
        this.sirenService = sirenService;
        this.routingCodeService = routingCodeService;
        this.platformService = platformService;
    }

    public AnnuaireAddressLineDTO addressLineToAnnuaireAddressLineDTO(AddressLine addressLine) {
        if (addressLine == null) {
            return null;
        } else {
            return elaborateAnnuaireAddressLineDTO(addressLine);
        }
    }

    public AnnuaireAddressLineDTO addressLineToAnnuaireAddressLineDTOWithFields(AddressLine addressLine, List<String> fieldsToReturn) {
        AnnuaireAddressLineDTO addressLineDTO = this.elaborateAnnuaireAddressLineDTO(addressLine);
        processFieldsToNull(addressLineDTO, fieldsToReturn, AddressLineDtoFields.values(), null);
        processFieldsToNull(addressLineDTO.getCodeRoutage(), fieldsToReturn, AnnuaireCodeRoutageFields.values(), () ->
            addressLineDTO.setCodeRoutage(null)
        );
        processFieldsToNull(
            addressLineDTO.getEtablissement(),
            fieldsToReturn,
            AnnuaireSiretFields.values(),
            () -> addressLineDTO.setEtablissement(null),
            SIREN,
            SIRET
        );
        processFieldsToNull(
            addressLineDTO.getUniteLegale(),
            fieldsToReturn,
            AnnuaireSirenFields.values(),
            () -> addressLineDTO.setUniteLegale(null),
            SIREN
        );
        processFieldsToNull(addressLineDTO.getPlateforme(), fieldsToReturn, AnnuairePlatformFields.values(), () ->
            addressLineDTO.setPlateforme(null)
        );
        return addressLineDTO;
    }

    private <T, F extends Enum<F>> void processFieldsToNull(
        T dto,
        List<String> fieldsToReturn,
        F[] fieldEnum,
        Runnable nullSetter,
        String... mandatoryFields
    ) {
        List<String> fieldsToBeNull = Arrays.stream(fieldEnum)
            .map(Enum::name)
            .filter(field -> !fieldsToReturn.contains(field))
            .collect(Collectors.toList());
        for (String mandatoryField : mandatoryFields) {
            if (!fieldsToBeNull.contains(mandatoryField)) {
                fieldsToBeNull.add(mandatoryField);
            }
        }
        if (nullSetter != null && fieldsToBeNull.size() == fieldEnum.length) {
            nullSetter.run();
        } else {
            setFieldsToNull(dto, fieldsToBeNull);
        }
    }

    private <T> void setFieldsToNull(T dto, List<String> fieldsToBeNull) {
        if (dto != null) {
            fieldsToBeNull.forEach(field -> {
                try {
                    Field prop = dto.getClass().getDeclaredField(field);
                    prop.setAccessible(true);
                    prop.set(dto, null);
                } catch (NoSuchFieldException | IllegalAccessException e) {
                    throw new RuntimeException("Error occurred while accessing or modifying the field: " + e.getMessage());
                }
            });
        }
    }

    public AnnuaireAddressLineDTO elaborateAnnuaireAddressLineDTO(AddressLine addressLine) {
        AnnuaireAddressLineDTO annuaireAddressLineDTO = new AnnuaireAddressLineDTO();
        annuaireAddressLineDTO.setCreePar(addressLine.getCreationBy());
        annuaireAddressLineDTO.setDateCreation(addressLine.getCreationDate());
        annuaireAddressLineDTO.setDateDebutEffet(addressLine.getEffectBeginDate());
        annuaireAddressLineDTO.setDateFinEffet(addressLine.getEffectEndDate());
        annuaireAddressLineDTO.setIdentifiantAdressage(addressLine.getAddressLineID());
        annuaireAddressLineDTO.setSuffixeAdressage(addressLine.getAddressSuffix());
        annuaireAddressLineDTO.setDateFinEffective(addressLine.getEffectiveEndDate());
        HistorisationResponse historisation = new HistorisationResponse();
        historisation.setIdInstance(addressLine.getInstanceID());
        annuaireAddressLineDTO.setHistorisation(historisation);
        RoutingCode routingCode;
        Siret siret;
        Siren siren;

        if (addressLine.getFkAddressLineRoutingCode() != null) {
            routingCode = addressLine.getFkAddressLineRoutingCode();
            siret = routingCode.getFkRoutingCodeSiret();
            siren = siret.getFkSiretSiren();
        } else if (addressLine.getFkAddressLineSiret() != null) {
            routingCode = null;
            siret = addressLine.getFkAddressLineSiret();
            siren = siret.getFkSiretSiren();
        } else {
            routingCode = null;
            siret = null;
            siren = addressLine.getFkAddressLineSiren();
        }

        annuaireAddressLineDTO.setSiren(siren.getSiren());
        annuaireAddressLineDTO.setSiret(siret != null ? siret.getSiret() : null);
        annuaireAddressLineDTO.setCodeRoutage(routingCode != null ? setRoutingCode(routingCode) : null);
        annuaireAddressLineDTO.setEtablissement(this.annuaireSiretMapper.elaborateAnnuaireSiretDTOWithoutHistorisation(siret));
        annuaireAddressLineDTO.setUniteLegale(this.annuaireSirenMapper.sirenToAnnuaireSirenWithOutSirenDTO(siren));
        annuaireAddressLineDTO.setPlateforme(
            this.annuairePlatformMapper.platformToAnnuairePlatformDTO(addressLine.getFkAddressLinePlatform())
        );
        return annuaireAddressLineDTO;
    }

    private AnnuaireCodeRoutageDTO setRoutingCode(RoutingCode routingCode) {
        AnnuaireCodeRoutageDTO annuaireCodeRoutageDTO = new AnnuaireCodeRoutageDTO();
        annuaireCodeRoutageDTO.setEtatAdministratif(routingCode.getStatus());
        annuaireCodeRoutageDTO.setGestionEngagementJuridique(routingCode.getLegalEngagementManagement());
        annuaireCodeRoutageDTO.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        annuaireCodeRoutageDTO.setLibelleCodeRoutage(routingCode.getRoutingCodeLabel());
        annuaireCodeRoutageDTO.setTypeIdentifiantRoutage(routingCode.getRoutingCodeType());

        annuaireCodeRoutageDTO.setAdresse(getAnnuaireAdresseDTO(routingCode));

        return annuaireCodeRoutageDTO;
    }

    private static AnnuaireAdresseDTO getAnnuaireAdresseDTO(RoutingCode routingCode) {
        AnnuaireAdresseDTO annuaireAdresseDTO = new AnnuaireAdresseDTO();
        annuaireAdresseDTO.setLigneAdresse1(routingCode.getAddressLine1());
        annuaireAdresseDTO.setLigneAdresse2(routingCode.getAddressLine2());
        annuaireAdresseDTO.setLigneAdresse3(routingCode.getAddressLine3());
        annuaireAdresseDTO.setCodePostal(routingCode.getAddressPostalCode());
        annuaireAdresseDTO.setSubDivisionPays(routingCode.getAddressCountrySubdivision());
        annuaireAdresseDTO.setLocalite(routingCode.getAddressCity());
        annuaireAdresseDTO.setCodePays(routingCode.getAddressCountryCode());
        return annuaireAdresseDTO;
    }

    public AddressLineDTO createAdresseLineDtoFromPPF(
        AnnuaireAddressLineRequestResponse annuaireAddressLineRequestResponse,
        AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody
    ) {
        AddressLineDTO addressLineDTO = new AddressLineDTO();
        String currentUser = SecurityUtils.getCurrentUserLogin().orElse(null);
        addressLineDTO.setInstanceID(annuaireAddressLineRequestResponse.getIdInstance());
        addressLineDTO.setAddressLineID(annuaireAddressLineRequestResponse.getIdentifiantAdressage());
        addressLineDTO.setEffectBeginDate(LocalDate.parse(annuaireAdressLineRequestBody.getPeriodeEffet().getDateDebutEffet(), formatter));
        addressLineDTO.setEffectEndDate(
            annuaireAdressLineRequestBody.getPeriodeEffet().getDateFinEffet() != null
                ? LocalDate.parse(annuaireAdressLineRequestBody.getPeriodeEffet().getDateFinEffet(), formatter)
                : null
        );
        addressLineDTO.setAddressSuffix(annuaireAdressLineRequestBody.getInformationAdressage().getSuffixeAdressage());
        addressLineDTO.setCreationDate(LocalDate.now());
        addressLineDTO.setCreationBy(currentUser);
        addressLineDTO.setFkAddressLinePlatform(
            platformService.findByMatricule(annuaireAdressLineRequestBody.getInformationAdressage().getMatriculePlateforme()).orElse(null)
        );
        InformationAdressageDTO informationAnnuaire = annuaireAdressLineRequestBody.getInformationAdressage();
        if (informationAnnuaire.getIdentifiantRoutage() != null) {
            addressLineDTO.setFkAddressLineRoutingCode(
                routingCodeService
                    .findByRoutingCodeIDAndSiret(informationAnnuaire.getIdentifiantRoutage(), informationAnnuaire.getSiret())
                    .orElse(null)
            );
        } else if (informationAnnuaire.getSiret() != null) {
            addressLineDTO.setFkAddressLineSiret(siretService.findLatestActiveSiret(informationAnnuaire.getSiret()).orElse(null));
        } else if (informationAnnuaire.getSiren() != null) {
            addressLineDTO.setFkAddressLineSiren(sirenService.findLatestActiveSiren(informationAnnuaire.getSiren()).orElse(null));
        }
        addressLineDTO.setLastModificationDate(Instant.now());
        addressLineDTO.setModifiedBy(currentUser);
        addressLineDTO.setNature(Nature.D);
        return addressLineDTO;
    }

    public AddressLineDTO mapToAddressLineDTO(
        RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO,
        AddressLineDTO exisitingAddressLineDTO
    ) {
        AddressLineDTO addressLineDTO = new AddressLineDTO();
        String currentUser = SecurityUtils.getCurrentUserLogin().orElse(null);
        addressLineDTO.setInstanceID(requestFlux14AdresseLigneDTO.getIdInstance());
        addressLineDTO.setAddressLineID(requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantAdressage());
        addressLineDTO.setEffectBeginDate(LocalDate.parse(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateDebutEffet(), formatter));
        addressLineDTO.setEffectEndDate(
            Objects.isNull(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateFinEffet())
                ? null
                : LocalDate.parse(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateFinEffet(), formatter)
        );
        addressLineDTO.setEffectiveEndDate(
            Objects.isNull(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDatefinEffective())
                ? null
                : LocalDate.parse(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDatefinEffective(), formatter)
        );
        addressLineDTO.setAddressSuffix(requestFlux14AdresseLigneDTO.getInformationsAdressage().getSuffixe());
        if (Objects.nonNull(exisitingAddressLineDTO)) {
            addressLineDTO.setCreationDate(exisitingAddressLineDTO.getCreationDate());
            addressLineDTO.setCreationBy(exisitingAddressLineDTO.getCreationBy());
        } else {
            addressLineDTO.setCreationDate(LocalDate.now());
            addressLineDTO.setCreationBy(currentUser);
        }

        addressLineDTO.setFkAddressLinePlatform(
            platformService.findByMatricule(requestFlux14AdresseLigneDTO.getMatriculePlateforme()).orElse(null)
        );
        Flux14InformationAdressageDTO informationAdressageFlux14DTO = requestFlux14AdresseLigneDTO.getInformationsAdressage();
        if (informationAdressageFlux14DTO.getIdentifiantRoutageDestinataire() != null) {
            addressLineDTO.setFkAddressLineRoutingCode(
                routingCodeService
                    .findByRoutingCodeIDAndSiret(
                        informationAdressageFlux14DTO.getIdentifiantRoutageDestinataire(),
                        informationAdressageFlux14DTO.getSiretDestinataire()
                    )
                    .orElse(null)
            );
        } else if (informationAdressageFlux14DTO.getSiretDestinataire() != null) {
            addressLineDTO.setFkAddressLineSiret(
                siretService.findLatestActiveSiret(informationAdressageFlux14DTO.getSiretDestinataire()).orElse(null)
            );
        } else if (informationAdressageFlux14DTO.getSirenDestinataire() != null) {
            addressLineDTO.setFkAddressLineSiren(
                sirenService.findLatestActiveSiren(informationAdressageFlux14DTO.getSirenDestinataire()).orElse(null)
            );
        }
        addressLineDTO.setLastModificationDate(Instant.now());
        addressLineDTO.setModifiedBy(currentUser);
        addressLineDTO.setNature(requestFlux14AdresseLigneDTO.getNature());
        return addressLineDTO;
    }
}

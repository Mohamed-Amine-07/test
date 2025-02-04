package com.generix.legalreferential.service.mapper.annuaire;

import static com.generix.legalreferential.config.Constants.SIREN;
import static com.generix.legalreferential.config.Constants.SIRET;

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
import com.generix.legalreferential.service.dto.custom.enumeration.*;
import com.generix.legalreferential.service.dto.custom.flux14.Flux14InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestAdresseLigneFlux14DTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLinePutRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import java.lang.reflect.Field;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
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
        processFieldsToNull(
            addressLineDTO.getCodeRoutage(),
            fieldsToReturn,
            AnnuaireCodeRoutageFields.values(),
            () -> addressLineDTO.setCodeRoutage(null)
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
        processFieldsToNull(
            addressLineDTO.getPlateforme(),
            fieldsToReturn,
            AnnuairePlatformFields.values(),
            () -> addressLineDTO.setPlateforme(null)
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
        List<String> fieldsToBeNull = Arrays
            .stream(fieldEnum)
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

    private AnnuaireAddressLineDTO elaborateAnnuaireAddressLineDTO(AddressLine addressLine) {
        AnnuaireAddressLineDTO annuaireAddressLineDTO = new AnnuaireAddressLineDTO();
        annuaireAddressLineDTO.setCreePar(addressLine.getCreationBy());
        annuaireAddressLineDTO.setDateCreation(addressLine.getCreationDate());
        annuaireAddressLineDTO.setDateDebutEffet(addressLine.getEffectBeginDate());
        annuaireAddressLineDTO.setDateFinEffet(addressLine.getEffectEndDate());
        annuaireAddressLineDTO.setIdentifiantAdressage(addressLine.getAddressLineID());
        annuaireAddressLineDTO.setSuffixeAdressage(addressLine.getAddressSuffix());
        annuaireAddressLineDTO.setDateFinEffective(addressLine.getEffectiveEndDate());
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
        annuaireAddressLineDTO.setEtablissement(this.annuaireSiretMapper.siretToAnnuaireSiretDTO(siret));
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
        annuaireAdresseDTO.setLibellePays(routingCode.getAddressCountryLabel());
        return annuaireAdresseDTO;
    }

    public AnnuaireAdressLinePutRequestBody toRequestBody(
        AnnuaireAdressLinePutRequestBody annuaireAdressLinePutRequestBody,
        AddressLine addressLine
    ) {
        if (annuaireAdressLinePutRequestBody.getInformationAdressage().getSuffixeAdressage() == null) {
            annuaireAdressLinePutRequestBody.getInformationAdressage().setSuffixeAdressage(addressLine.getAddressSuffix());
        }
        if (annuaireAdressLinePutRequestBody.getNature() == null) {
            annuaireAdressLinePutRequestBody.setNature(addressLine.getNature());
        }
        if (annuaireAdressLinePutRequestBody.getPeriodeEffet().getDateFinEffet() == null) {
            annuaireAdressLinePutRequestBody.getPeriodeEffet().setDateFinEffet(addressLine.getEffectEndDate().toString());
        }
        if (annuaireAdressLinePutRequestBody.getPeriodeEffet().getDateDebutEffet() == null) {
            annuaireAdressLinePutRequestBody.getPeriodeEffet().setDateDebutEffet(addressLine.getEffectBeginDate().toString());
        }
        if (
            (annuaireAdressLinePutRequestBody.getInformationAdressage().getSiren() == null) && (addressLine.getFkAddressLineSiren() != null)
        ) {
            annuaireAdressLinePutRequestBody.getInformationAdressage().setSiren(addressLine.getFkAddressLineSiren().getSiren());
        }
        if (
            (annuaireAdressLinePutRequestBody.getInformationAdressage().getSiret() == null) && (addressLine.getFkAddressLineSiret() != null)
        ) {
            annuaireAdressLinePutRequestBody.getInformationAdressage().setSiret(addressLine.getFkAddressLineSiret().getSiret());
            annuaireAdressLinePutRequestBody
                .getInformationAdressage()
                .setSiren(addressLine.getFkAddressLineSiret().getFkSiretSiren().getSiren());
        }
        if (
            (annuaireAdressLinePutRequestBody.getInformationAdressage().getIdentifiantRoutage() == null) &&
            (addressLine.getFkAddressLineRoutingCode() != null)
        ) {
            annuaireAdressLinePutRequestBody
                .getInformationAdressage()
                .setIdentifiantRoutage(addressLine.getFkAddressLineRoutingCode().getRoutingCodeID());
            annuaireAdressLinePutRequestBody
                .getInformationAdressage()
                .setSiret(addressLine.getFkAddressLineRoutingCode().getFkRoutingCodeSiret().getSiret());
            annuaireAdressLinePutRequestBody
                .getInformationAdressage()
                .setSiren(
                    siretService
                        .findBySiretLatest(addressLine.getFkAddressLineRoutingCode().getFkRoutingCodeSiret().getSiret())
                        .get()
                        .getFkSiretSiren()
                        .getSiren()
                );
        }
        if (
            (annuaireAdressLinePutRequestBody.getInformationAdressage().getMatriculePlateforme() == null) &&
            (addressLine.getFkAddressLinePlatform() != null)
        ) {
            annuaireAdressLinePutRequestBody
                .getInformationAdressage()
                .setMatriculePlateforme(addressLine.getFkAddressLinePlatform().getPlatformMatricule());
        }

        return annuaireAdressLinePutRequestBody;
    }

    public AddressLine hasFkFieldsInRequest(AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody, AddressLine addressLine) {
        List<String> FKFields = Arrays.asList("addressSuffix", "fkAddressLineRoutingCode", "fkAddressLineSiren", "fkAddressLineSiret");
        List<String> RequestFkFields = Arrays.asList("siren", "siret", "identifiantRoutage", "suffixeAdressage");

        for (String fieldName : RequestFkFields) {
            try {
                Field field = annuaireAdressLineRequestBody.getInformationAdressage().getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                Object value = field.get(annuaireAdressLineRequestBody.getInformationAdressage());

                if (value != null) {
                    for (String fieldAdressLine : FKFields) {
                        Field AdressLinefield = addressLine.getClass().getDeclaredField(fieldAdressLine);
                        AdressLinefield.setAccessible(true);
                        AdressLinefield.set(addressLine, null);
                    }
                }
            } catch (NoSuchFieldException | IllegalAccessException e) {
                log.error("Error accessing field '{}' in AnnuaireAdressLineRequestBody class: {}", fieldName, e.getMessage());
                throw new RuntimeException("Error accessing field in AnnuaireAdressLineRequestBody class: " + fieldName, e);
            }
        }
        return addressLine;
    }

    public AddressLineDTO createAdresseLineDtoFromPPF(
        AnnuaireAddressLineRequestResponse annuaireAddressLineRequestResponse,
        AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody
    ) {
        AddressLineDTO addressLineDTO = new AddressLineDTO();
        String currentUser = SecurityUtils.getCurrentUserLogin().get();
        addressLineDTO.setInstanceID(annuaireAddressLineRequestResponse.getIdInstance());
        addressLineDTO.setAddressLineID(annuaireAddressLineRequestResponse.getIdentifiantAdressage());
        addressLineDTO.setEffectBeginDate(LocalDate.parse(annuaireAdressLineRequestBody.getPeriodeEffet().getDateDebutEffet(), formatter));
        addressLineDTO.setEffectEndDate(LocalDate.parse(annuaireAdressLineRequestBody.getPeriodeEffet().getDateFinEffet(), formatter));
        addressLineDTO.setAddressSuffix(annuaireAdressLineRequestBody.getInformationAdressage().getSuffixeAdressage());
        addressLineDTO.setCreationDate(LocalDate.now());
        addressLineDTO.setCreationBy(currentUser);
        addressLineDTO.setFkAddressLinePlatform(
            platformService.findByMatricule(annuaireAdressLineRequestBody.getInformationAdressage().getMatriculePlateforme()).orElse(null)
        );
        InformationAdressageDTO informationAnnuaire = annuaireAdressLineRequestBody.getInformationAdressage();
        if (informationAnnuaire.getIdentifiantRoutage() != null) {
            addressLineDTO.setFkAddressLineRoutingCode(
                routingCodeService.findByRoutingCodeID(informationAnnuaire.getIdentifiantRoutage()).orElse(null)
            );
        } else if (informationAnnuaire.getSiret() != null) {
            addressLineDTO.setFkAddressLineSiret(siretService.findBySiretLatest(informationAnnuaire.getSiret()).orElse(null));
        } else if (informationAnnuaire.getSiren() != null) {
            addressLineDTO.setFkAddressLineSiren(sirenService.findBySirenLatest(informationAnnuaire.getSiren()).orElse(null));
        }
        addressLineDTO.setLastModificationDate(Instant.now());
        addressLineDTO.setModifiedBy(currentUser);
        addressLineDTO.setNature(Nature.D);
        return addressLineDTO;
    }

    public AddressLineDTO mapToAddressLineDTO(
        RequestAdresseLigneFlux14DTO requestAdresseLigneFlux14DTO,
        Optional<AddressLineDTO> exisitingAddressLineDTO
    ) {
        AddressLineDTO addressLineDTO = new AddressLineDTO();
        String currentUser = SecurityUtils.getCurrentUserLogin().get();
        addressLineDTO.setInstanceID(requestAdresseLigneFlux14DTO.getIdInstance());
        addressLineDTO.setAddressLineID(requestAdresseLigneFlux14DTO.getInformationsAdressage().getIdentifiantAdressage());
        addressLineDTO.setEffectBeginDate(LocalDate.parse(requestAdresseLigneFlux14DTO.getPeriodeEffet().getDateDebutEffet(), formatter));
        addressLineDTO.setEffectEndDate(
            Objects.isNull(requestAdresseLigneFlux14DTO.getPeriodeEffet().getDateFinEffet())
                ? null
                : LocalDate.parse(requestAdresseLigneFlux14DTO.getPeriodeEffet().getDateFinEffet(), formatter)
        );
        addressLineDTO.setEffectiveEndDate(
            Objects.isNull(requestAdresseLigneFlux14DTO.getPeriodeEffet().getDatefinEffective())
                ? null
                : LocalDate.parse(requestAdresseLigneFlux14DTO.getPeriodeEffet().getDatefinEffective(), formatter)
        );
        addressLineDTO.setAddressSuffix(requestAdresseLigneFlux14DTO.getInformationsAdressage().getSuffixe());
        if (exisitingAddressLineDTO.isPresent()) {
            addressLineDTO.setCreationDate(exisitingAddressLineDTO.get().getCreationDate());
            addressLineDTO.setCreationBy(exisitingAddressLineDTO.get().getCreationBy());
        } else {
            addressLineDTO.setCreationDate(LocalDate.now());
            addressLineDTO.setCreationBy(currentUser);
        }

        addressLineDTO.setFkAddressLinePlatform(
            platformService.findByMatricule(requestAdresseLigneFlux14DTO.getMatriculePlateforme()).orElse(null)
        );
        Flux14InformationAdressageDTO informationAdressageFlux14DTO = requestAdresseLigneFlux14DTO.getInformationsAdressage();
        if (informationAdressageFlux14DTO.getIdentifiantRoutageDestinataire() != null) {
            addressLineDTO.setFkAddressLineRoutingCode(
                routingCodeService.findByRoutingCodeID(informationAdressageFlux14DTO.getIdentifiantRoutageDestinataire()).orElse(null)
            );
        } else if (informationAdressageFlux14DTO.getSiretDestinataire() != null) {
            addressLineDTO.setFkAddressLineSiret(
                siretService.findBySiretLatest(informationAdressageFlux14DTO.getSiretDestinataire()).orElse(null)
            );
        } else if (informationAdressageFlux14DTO.getSirenDestinataire() != null) {
            addressLineDTO.setFkAddressLineSiren(
                sirenService.findBySirenLatest(informationAdressageFlux14DTO.getSirenDestinataire()).orElse(null)
            );
        }
        addressLineDTO.setLastModificationDate(Instant.now());
        addressLineDTO.setModifiedBy(currentUser);
        addressLineDTO.setNature(requestAdresseLigneFlux14DTO.getNature());
        return addressLineDTO;
    }
}

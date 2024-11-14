package com.generix.legalreferential.service.mapper.annuaire;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.PlatformService;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireCodeRoutageDTO;

import java.lang.reflect.Field;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.generix.legalreferential.service.dto.custom.enumeration.*;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import org.springframework.stereotype.Service;

import static com.generix.legalreferential.config.Constants.SIREN;
import static com.generix.legalreferential.config.Constants.SIRET;

@Service
public class AnnuaireAddressLineMapper {

    private final AnnuaireSiretMapper annuaireSiretMapper;
    private final AnnuaireSirenMapper annuaireSirenMapper;
    private final AnnuairePlatformMapper annuairePlatformMapper;
    private final RoutingCodeService routingCodeService;
    private final SirenService sirenService;
    private final SiretService siretService;

    private final PlatformService platformService;
    private static final String DATE_PATTERN = "yyyy-MM-dd";

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);

    public AnnuaireAddressLineMapper(
        AnnuaireSiretMapper annuaireSiretMapper,
        AnnuaireSirenMapper annuaireSirenMapper,
        AnnuairePlatformMapper annuairePlatformMapper,
        RoutingCodeService routingCodeService, SirenService sirenService, SiretService siretService, PlatformService platformService
    ) {
        this.annuaireSiretMapper = annuaireSiretMapper;
        this.annuaireSirenMapper = annuaireSirenMapper;
        this.annuairePlatformMapper = annuairePlatformMapper;
        this.routingCodeService = routingCodeService;
        this.sirenService = sirenService;
        this.siretService = siretService;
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
    processFieldsToNull(addressLineDTO.getCodeRoutage(), fieldsToReturn, AnnuaireCodeRoutageFields.values(), () -> addressLineDTO.setCodeRoutage(null));
    processFieldsToNull(addressLineDTO.getEtablissement(), fieldsToReturn, AnnuaireSiretFields.values(), () -> addressLineDTO.setEtablissement(null), SIREN, SIRET);
    processFieldsToNull(addressLineDTO.getUniteLegale(), fieldsToReturn, AnnuaireSirenFields.values(), () -> addressLineDTO.setUniteLegale(null), SIREN);
    processFieldsToNull(addressLineDTO.getPlateforme(), fieldsToReturn, AnnuairePlatformFields.values(), () -> addressLineDTO.setPlateforme(null));
    return addressLineDTO;
}
    private <T, F extends Enum<F>> void processFieldsToNull(T dto, List<String> fieldsToReturn, F[] fieldEnum, Runnable nullSetter, String... mandatoryFields) {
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

    private AnnuaireAddressLineDTO elaborateAnnuaireAddressLineDTO(AddressLine addressLine) {
        AnnuaireAddressLineDTO annuaireAddressLineDTO = new AnnuaireAddressLineDTO();
        annuaireAddressLineDTO.setCreePar(addressLine.getCreationBy());
        annuaireAddressLineDTO.setDateCreation(addressLine.getCreationDate());
        annuaireAddressLineDTO.setDateDebutEffet(addressLine.getEffectBeginDate());
        annuaireAddressLineDTO.setDateDerniereModification(
            addressLine.getLastModificationDate().atZone(ZoneId.systemDefault()).toLocalDate()
        );
        annuaireAddressLineDTO.setDateFinEffet(addressLine.getEffectEndDate());
        annuaireAddressLineDTO.setIdentifiantAdressage(addressLine.getAddressLineID());
        annuaireAddressLineDTO.setModifieePar(addressLine.getModifiedBy());
        annuaireAddressLineDTO.setSuffixeAdressage(addressLine.getAddressSuffix());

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



    public AnnuaireAdressLineRequestBody toRequestBody(AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody ,AddressLine addressLine)  {
        hasFkFieldsInRequest(annuaireAdressLineRequestBody,addressLine);
        if (annuaireAdressLineRequestBody.getInformationAnnuaire().getSuffixeAdressage() == null) {
            annuaireAdressLineRequestBody.getInformationAnnuaire().setSuffixeAdressage(addressLine.getAddressSuffix());
        }
        if (annuaireAdressLineRequestBody.getPeriodeEffet().getDateFinEffet() == null) {
            annuaireAdressLineRequestBody.getPeriodeEffet().setDateFinEffet(addressLine.getEffectEndDate().toString());
        }
        if (annuaireAdressLineRequestBody.getPeriodeEffet().getDateDebutEffet() == null) {
            annuaireAdressLineRequestBody.getPeriodeEffet().setDateDebutEffet(addressLine.getEffectBeginDate().toString());
        }
        if ((annuaireAdressLineRequestBody.getInformationAnnuaire().getSiren() == null)&& (addressLine.getFkAddressLineSiren() != null)) {
            annuaireAdressLineRequestBody.getInformationAnnuaire().setSiren(addressLine.getFkAddressLineSiren().getSiren());
        }
        if ((annuaireAdressLineRequestBody.getInformationAnnuaire().getSiret() == null) && (addressLine.getFkAddressLineSiret() != null)) {
            annuaireAdressLineRequestBody.getInformationAnnuaire().setSiret(addressLine.getFkAddressLineSiret().getSiret());
            annuaireAdressLineRequestBody.getInformationAnnuaire().setSiren(addressLine.getFkAddressLineSiret().getFkSiretSiren().getSiren());

        }
        if ((annuaireAdressLineRequestBody.getInformationAnnuaire().getIdentifiantRoutage() == null) && (addressLine.getFkAddressLineRoutingCode() != null)) {
            annuaireAdressLineRequestBody.getInformationAnnuaire().setIdentifiantRoutage(addressLine.getFkAddressLineRoutingCode().getRoutingCodeID()) ;
            annuaireAdressLineRequestBody.getInformationAnnuaire().setSiret(addressLine.getFkAddressLineRoutingCode().getFkRoutingCodeSiret().getSiret());
            annuaireAdressLineRequestBody.getInformationAnnuaire().setSiren(siretService.findBySiret(addressLine.getFkAddressLineRoutingCode().getFkRoutingCodeSiret().getSiret()).get().getFkSiretSiren().getSiren());
        }
        if ((annuaireAdressLineRequestBody.getInformationAnnuaire().getMatriculePlateforme() == null) && (addressLine.getFkAddressLinePlatform() != null)) {
            annuaireAdressLineRequestBody.getInformationAnnuaire().setMatriculePlateforme(addressLine.getFkAddressLinePlatform().getPlatformMatricule());
        }

        return annuaireAdressLineRequestBody;
    }



        public  AddressLine hasFkFieldsInRequest(AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody  ,AddressLine addressLine) {

            List<String> FKFields = Arrays.asList("addressSuffix", "fkAddressLineRoutingCode", "fkAddressLineSiren", "fkAddressLineSiret");
            List<String> RequestFkFields = Arrays.asList("siren", "siret", "identifiantRoutage", "suffixeAdressage");

            for (String fieldName : RequestFkFields) {
                try {
                    Field field = annuaireAdressLineRequestBody.getInformationAnnuaire().getClass().getDeclaredField(fieldName);
                    field.setAccessible(true);
                    Object value = field.get(annuaireAdressLineRequestBody.getInformationAnnuaire());

                    if (value != null) {
                        for (String fieldAdressLine : FKFields) {
                            Field AdressLinefield = addressLine.getClass().getDeclaredField(fieldAdressLine);
                            AdressLinefield.setAccessible(true);
                            AdressLinefield.set(addressLine,null);
                        }
                    }
                } catch (NoSuchFieldException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
            return addressLine;
        }

}

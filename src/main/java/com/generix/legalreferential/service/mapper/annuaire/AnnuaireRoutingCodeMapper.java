package com.generix.legalreferential.service.mapper.annuaire;

import static com.generix.legalreferential.shared.Constants.SIREN;
import static com.generix.legalreferential.shared.Constants.SIRET;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeDto;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireCodeRoutageFields;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageUpdateRequest;
import com.generix.legalreferential.service.dto.custom.response.HistorisationResponse;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class AnnuaireRoutingCodeMapper {

    private final SiretService siretService;
    private final AnnuaireSiretMapper annuaireSiretMapper;

    public AnnuaireRoutingCodeMapper(SiretService siretService, AnnuaireSiretMapper annuaireSiretMapper) {
        this.siretService = siretService;
        this.annuaireSiretMapper = annuaireSiretMapper;
    }

    public RoutingCodeDTO AnnuaireCodeRoutageRequestToDto(AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest) {
        if (null != annuaireCodeRoutageRequest) {
            RoutingCodeDTO routingCode = new RoutingCodeDTO();

            routingCode.setRoutingCodeID(annuaireCodeRoutageRequest.getIdentifiantRoutage());
            routingCode.setStatus(annuaireCodeRoutageRequest.getEtatAdministratif());
            routingCode.setRoutingCodeLabel(annuaireCodeRoutageRequest.getLibelleCodeRoutage());
            routingCode.setAddressLine1(annuaireCodeRoutageRequest.getAdresse().getLigneAdresse1());
            routingCode.setAddressLine2(annuaireCodeRoutageRequest.getAdresse().getLigneAdresse2());
            routingCode.setAddressLine3(annuaireCodeRoutageRequest.getAdresse().getLigneAdresse3());
            routingCode.setAddressCountryCode(annuaireCodeRoutageRequest.getAdresse().getCodePays());
            routingCode.setAddressCountryLabel(annuaireCodeRoutageRequest.getAdresse().getLibellePays());
            routingCode.setAddressPostalCode(annuaireCodeRoutageRequest.getAdresse().getCodePostal());
            routingCode.setRoutingCodeType(annuaireCodeRoutageRequest.getTypeIdentifiantRoutage());
            routingCode.setAddressCountrySubdivision(annuaireCodeRoutageRequest.getAdresse().getSubDivisionPays());
            routingCode.setAddressCity(annuaireCodeRoutageRequest.getAdresse().getLocalite());
            routingCode.setLegalEngagementManagement(annuaireCodeRoutageRequest.getGestionEngagementJuridique());
            routingCode.setAdministrativeStatus(annuaireCodeRoutageRequest.getEtatAdministratif().name());
            routingCode.setFkRoutingCodeSiret(siretService.findLatestActiveSiret(annuaireCodeRoutageRequest.getSiret()).orElse(null));

            return routingCode;
        } else {
            return null;
        }
    }

    public RoutingCodeDTO AnnuaireCodeRoutageUpdateRequestToDto(
        RoutingCode existingRoutingCode,
        AnnuaireCodeRoutageUpdateRequest annuaireCodeRoutageUpdateRequest
    ) {
        if (null != annuaireCodeRoutageUpdateRequest) {
            RoutingCodeDTO routingCode = new RoutingCodeDTO();
            routingCode.setRoutingCodeID(existingRoutingCode.getRoutingCodeID());
            routingCode.setFkRoutingCodeSiret(siretService.findBysiret(existingRoutingCode.getFkRoutingCodeSiret().getSiret()));
            routingCode.setStatus(annuaireCodeRoutageUpdateRequest.getEtatAdministratif());
            routingCode.setAdministrativeStatus(annuaireCodeRoutageUpdateRequest.getEtatAdministratif().toString());
            routingCode.setRoutingCodeLabel(annuaireCodeRoutageUpdateRequest.getLibelleCodeRoutage());
            if (annuaireCodeRoutageUpdateRequest.getAdresse() != null) {
                if (annuaireCodeRoutageUpdateRequest.getAdresse().getLigneAdresse1() != null) {
                    routingCode.setAddressLine1(annuaireCodeRoutageUpdateRequest.getAdresse().getLigneAdresse1());
                }
                if (annuaireCodeRoutageUpdateRequest.getAdresse().getLigneAdresse2() != null) {
                    routingCode.setAddressLine2(annuaireCodeRoutageUpdateRequest.getAdresse().getLigneAdresse2());
                }
                if (annuaireCodeRoutageUpdateRequest.getAdresse().getLigneAdresse3() != null) {
                    routingCode.setAddressLine3(annuaireCodeRoutageUpdateRequest.getAdresse().getLigneAdresse3());
                }
                if (annuaireCodeRoutageUpdateRequest.getAdresse().getCodePays() != null) {
                    routingCode.setAddressCountryCode(annuaireCodeRoutageUpdateRequest.getAdresse().getCodePays());
                }
                if (annuaireCodeRoutageUpdateRequest.getAdresse().getLibellePays() != null) {
                    routingCode.setAddressCountryLabel(annuaireCodeRoutageUpdateRequest.getAdresse().getLibellePays());
                }
                if (annuaireCodeRoutageUpdateRequest.getAdresse().getCodePostal() != null) {
                    routingCode.setAddressPostalCode(annuaireCodeRoutageUpdateRequest.getAdresse().getCodePostal());
                }
                if (annuaireCodeRoutageUpdateRequest.getAdresse().getSubDivisionPays() != null) {
                    routingCode.setAddressCountrySubdivision(annuaireCodeRoutageUpdateRequest.getAdresse().getSubDivisionPays());
                }
                if (annuaireCodeRoutageUpdateRequest.getAdresse().getLocalite() != null) {
                    routingCode.setAddressCity(annuaireCodeRoutageUpdateRequest.getAdresse().getLocalite());
                }
            }
            routingCode.setRoutingCodeType(annuaireCodeRoutageUpdateRequest.getTypeIdentifiantRoutage());
            routingCode.setAdministrativeStatus(annuaireCodeRoutageUpdateRequest.getEtatAdministratif().name());
            routingCode.setLegalEngagementManagement(annuaireCodeRoutageUpdateRequest.getGestionEngagementJuridique());
            routingCode.setInstanceID(existingRoutingCode.getInstanceID());
            return routingCode;
        } else {
            return null;
        }
    }

    public AnnuaireRoutingCodeDto entitytoAnnuaireCodeRoutageRequest(RoutingCode routingCode) {
        AnnuaireRoutingCodeDto codeRoutageRequest = new AnnuaireRoutingCodeDto();
        codeRoutageRequest.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        codeRoutageRequest.setEtatAdministratif(routingCode.getStatus());
        codeRoutageRequest.setLibelleCodeRoutage(routingCode.getRoutingCodeLabel());
        codeRoutageRequest.setAdresse(setAdresseDtoFromRoutingCode(routingCode));
        codeRoutageRequest.setGestionEngagementJuridique(routingCode.getLegalEngagementManagement());
        codeRoutageRequest.setSiret(routingCode.getFkRoutingCodeSiret().getSiret());
        codeRoutageRequest.setTypeIdentifiantRoutage(routingCode.getRoutingCodeType());
        HistorisationResponse historisation = new HistorisationResponse();
        historisation.setIdInstance(routingCode.getInstanceID());
        codeRoutageRequest.setHistorisation(historisation);
        return codeRoutageRequest;
    }

    AnnuaireAdresseDTO setAdresseDtoFromRoutingCode(RoutingCode routingCode) {
        AnnuaireAdresseDTO annuaireAdresseDTO = new AnnuaireAdresseDTO();
        annuaireAdresseDTO.setLigneAdresse1(routingCode.getAddressLine1());
        annuaireAdresseDTO.setLigneAdresse2(routingCode.getAddressLine2());
        annuaireAdresseDTO.setLigneAdresse3(routingCode.getAddressLine3());
        annuaireAdresseDTO.setCodePays(routingCode.getAddressCountryCode());
        annuaireAdresseDTO.setLibellePays(routingCode.getAddressCountryLabel());
        annuaireAdresseDTO.setCodePostal(routingCode.getAddressPostalCode());
        annuaireAdresseDTO.setLocalite(routingCode.getAddressCity());
        annuaireAdresseDTO.setSubDivisionPays(routingCode.getAddressCountrySubdivision());
        return annuaireAdresseDTO;
    }

    public AnnuaireRoutingCodeDto entitytoAnnuaireCodeRoutageRequestWithFields(RoutingCode routingCode, List<String> fieldsToReturn) {
        AnnuaireRoutingCodeDto annuaireRoutingCodeDto = this.entitytoAnnuaireCodeRoutageRequest(routingCode);
        processFieldsToNull(annuaireRoutingCodeDto, fieldsToReturn, AnnuaireCodeRoutageFields.values(), null);

        return annuaireRoutingCodeDto;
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

    public RoutingCodeDTO AnnuaireCodeRoutageRequestToEntity(
        AnnuaireCodeRoutageUpdateRequest annuaireCodeRoutageRequest,
        RoutingCode existingRoutingCode
    ) {
        RoutingCodeDTO routingCode = new RoutingCodeDTO();
        if (annuaireCodeRoutageRequest == null) {
            return routingCode;
        }
        routingCode.setRoutingCodeID(existingRoutingCode.getRoutingCodeID());
        routingCode.setStatus(
            annuaireCodeRoutageRequest.getEtatAdministratif() != null
                ? annuaireCodeRoutageRequest.getEtatAdministratif()
                : existingRoutingCode.getStatus()
        );
        routingCode.setRoutingCodeLabel(
            annuaireCodeRoutageRequest.getLibelleCodeRoutage() != null
                ? annuaireCodeRoutageRequest.getLibelleCodeRoutage()
                : existingRoutingCode.getRoutingCodeLabel()
        );
        routingCode.setAddressLine1(
            annuaireCodeRoutageRequest.getAdresse() != null && annuaireCodeRoutageRequest.getAdresse().getLigneAdresse1() != null
                ? annuaireCodeRoutageRequest.getAdresse().getLigneAdresse1()
                : existingRoutingCode.getAddressLine1()
        );
        routingCode.setAddressLine2(
            annuaireCodeRoutageRequest.getAdresse() != null && annuaireCodeRoutageRequest.getAdresse().getLigneAdresse2() != null
                ? annuaireCodeRoutageRequest.getAdresse().getLigneAdresse2()
                : existingRoutingCode.getAddressLine2()
        );
        routingCode.setAddressLine3(
            annuaireCodeRoutageRequest.getAdresse() != null && annuaireCodeRoutageRequest.getAdresse().getLigneAdresse3() != null
                ? annuaireCodeRoutageRequest.getAdresse().getLigneAdresse3()
                : existingRoutingCode.getAddressLine3()
        );
        routingCode.setAddressCountryCode(
            annuaireCodeRoutageRequest.getAdresse() != null && annuaireCodeRoutageRequest.getAdresse().getCodePays() != null
                ? annuaireCodeRoutageRequest.getAdresse().getCodePays()
                : existingRoutingCode.getAddressCountryCode()
        );
        routingCode.setAddressCountryLabel(
            annuaireCodeRoutageRequest.getAdresse() != null && annuaireCodeRoutageRequest.getAdresse().getLibellePays() != null
                ? annuaireCodeRoutageRequest.getAdresse().getLibellePays()
                : existingRoutingCode.getAddressCountryLabel()
        );
        routingCode.setAddressPostalCode(
            annuaireCodeRoutageRequest.getAdresse() != null && annuaireCodeRoutageRequest.getAdresse().getCodePostal() != null
                ? annuaireCodeRoutageRequest.getAdresse().getCodePostal()
                : existingRoutingCode.getAddressPostalCode()
        );
        routingCode.setAddressCountrySubdivision(
            annuaireCodeRoutageRequest.getAdresse() != null && annuaireCodeRoutageRequest.getAdresse().getSubDivisionPays() != null
                ? annuaireCodeRoutageRequest.getAdresse().getSubDivisionPays()
                : existingRoutingCode.getAddressCountrySubdivision()
        );
        routingCode.setAddressCity(
            annuaireCodeRoutageRequest.getAdresse() != null && annuaireCodeRoutageRequest.getAdresse().getLocalite() != null
                ? annuaireCodeRoutageRequest.getAdresse().getLocalite()
                : existingRoutingCode.getAddressCity()
        );
        routingCode.setRoutingCodeType(
            annuaireCodeRoutageRequest.getTypeIdentifiantRoutage() != null
                ? annuaireCodeRoutageRequest.getTypeIdentifiantRoutage()
                : existingRoutingCode.getRoutingCodeType()
        );
        routingCode.setLegalEngagementManagement(
            annuaireCodeRoutageRequest.getGestionEngagementJuridique() != null
                ? annuaireCodeRoutageRequest.getGestionEngagementJuridique()
                : existingRoutingCode.getLegalEngagementManagement()
        );
        routingCode.setAdministrativeStatus(
            annuaireCodeRoutageRequest.getEtatAdministratif() != null
                ? annuaireCodeRoutageRequest.getEtatAdministratif().toString()
                : existingRoutingCode.getAdministrativeStatus()
        );
        routingCode.setFkRoutingCodeSiret(siretService.findBysiret(existingRoutingCode.getFkRoutingCodeSiret().getSiret()));
        routingCode.setInstanceID(existingRoutingCode.getInstanceID());
        return routingCode;
    }

    public AnnuaireRoutingCodeWithSirenAndSiret entityToAnnuaireRoutingCodeWithSirenAndSiretDto(RoutingCode routingCode) {
        AnnuaireRoutingCodeWithSirenAndSiret annuaireRoutingCodeWithSirenAndSiret = new AnnuaireRoutingCodeWithSirenAndSiret();
        annuaireRoutingCodeWithSirenAndSiret.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        annuaireRoutingCodeWithSirenAndSiret.setEtatAdministratif(routingCode.getStatus());
        annuaireRoutingCodeWithSirenAndSiret.setLibelleCodeRoutage(routingCode.getRoutingCodeLabel());
        annuaireRoutingCodeWithSirenAndSiret.setAdresse(setAdresseDtoFromRoutingCode(routingCode));
        annuaireRoutingCodeWithSirenAndSiret.setGestionEngagementJuridique(routingCode.getLegalEngagementManagement());
        annuaireRoutingCodeWithSirenAndSiret.setSiret(routingCode.getFkRoutingCodeSiret().getSiret());
        annuaireRoutingCodeWithSirenAndSiret.setTypeIdentifiantRoutage(routingCode.getRoutingCodeType());
        annuaireRoutingCodeWithSirenAndSiret.setEtablissement(
            annuaireSiretMapper.elaborateAnnuaireSiretWithSirenDTO(routingCode.getFkRoutingCodeSiret())
        );
        HistorisationResponse historisation = new HistorisationResponse();
        historisation.setIdInstance(routingCode.getInstanceID());
        annuaireRoutingCodeWithSirenAndSiret.setHistorisation(historisation);
        return annuaireRoutingCodeWithSirenAndSiret;
    }

    public AnnuaireRoutingCodeWithSirenAndSiret entityToAnnuaireRoutingCodeWithSirenAndSiretDtoWithFields(
        RoutingCode routingCode,
        List<String> fieldsToReturn,
        List<String> inclure,
        Boolean IsForSearch
    ) {
        AnnuaireRoutingCodeWithSirenAndSiret annuaireRoutingCodeWithSirenAndSiret =
            this.entityToAnnuaireRoutingCodeWithSirenAndSiretDto(routingCode);
        annuaireRoutingCodeWithSirenAndSiret.setUniteLegale(annuaireRoutingCodeWithSirenAndSiret.getEtablissement().getUniteLegale());
        annuaireRoutingCodeWithSirenAndSiret.getEtablissement().setUniteLegale(null);
        if (!IsForSearch) {
            if (inclure == null || inclure.isEmpty()) {
                annuaireRoutingCodeWithSirenAndSiret.setEtablissement(null);
                annuaireRoutingCodeWithSirenAndSiret.setUniteLegale(null);
            } else if (!inclure.contains(SIRET)) {
                annuaireRoutingCodeWithSirenAndSiret.setEtablissement(null);
            } else if (!inclure.contains(SIREN)) {
                annuaireRoutingCodeWithSirenAndSiret.setUniteLegale(null);
            }
        }
        if (fieldsToReturn != null) {
            processFieldsToNull(annuaireRoutingCodeWithSirenAndSiret, fieldsToReturn, AnnuaireCodeRoutageFields.values(), null);
        }
        return annuaireRoutingCodeWithSirenAndSiret;
    }
}

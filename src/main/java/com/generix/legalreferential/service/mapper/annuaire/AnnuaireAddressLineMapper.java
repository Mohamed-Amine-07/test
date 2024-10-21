package com.generix.legalreferential.service.mapper.annuaire;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireCodeRoutageDTO;

import java.lang.reflect.Field;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.generix.legalreferential.service.dto.custom.enumeration.*;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSirenResponse;
import org.springframework.stereotype.Service;

@Service
public class AnnuaireAddressLineMapper {

    private final AnnuaireSiretMapper annuaireSiretMapper;
    private final AnnuaireSirenMapper annuaireSirenMapper;
    private final AnnuairePlatformMapper annuairePlatformMapper;

    public AnnuaireAddressLineMapper(
        AnnuaireSiretMapper annuaireSiretMapper,
        AnnuaireSirenMapper annuaireSirenMapper,
        AnnuairePlatformMapper annuairePlatformMapper
    ) {
        this.annuaireSiretMapper = annuaireSiretMapper;
        this.annuaireSirenMapper = annuaireSirenMapper;
        this.annuairePlatformMapper = annuairePlatformMapper;
    }

    public AnnuaireAddressLineDTO addressLineToAnnuaireAddressLineDTO(AddressLine addressLine) {
        if (addressLine == null) {
            return null;
        } else {
            return elaborateAnnuaireAddressLineDTO(addressLine);
        }
    }



    public AnnuaireAddressLineDTO addressLineToAnnuaireAddressLineDTOWithFields(AddressLine addressLine, List<String> fieldToReturn) {
        AnnuaireAddressLineDTO addressLineDTO = this.elaborateAnnuaireAddressLineDTO(addressLine);
        List<String> lstfieldsToBeNull = Arrays
            .stream(AnnuaireAddressLineFieldsRest.values())
            .map(el -> el.toString())
            .filter(el -> !fieldToReturn.contains(el))
            .collect(Collectors.toList());

        setFieldsToNull(addressLineDTO, lstfieldsToBeNull);
        lstfieldsToBeNull =
            Arrays
                .stream(AnnuaireCodeRoutageFields.values())
                .map(Object::toString)
                .filter(el -> !fieldToReturn.contains(el))
                .collect(Collectors.toList());

        if (lstfieldsToBeNull.size() == AnnuaireCodeRoutageFields.values().length) {
            addressLineDTO.setCodeRoutage(null);
        } else {
            setFieldsToNull(addressLineDTO.getCodeRoutage(), lstfieldsToBeNull);
        }

         lstfieldsToBeNull =
            Arrays
                .stream(AnnuaireSiretFields.values())
                .map(Object::toString)
                .filter(el -> !fieldToReturn.contains(el))
                .collect(Collectors.toList());
        if (!lstfieldsToBeNull.contains("siren")) {
            lstfieldsToBeNull.add("siren");
        }
        if (!lstfieldsToBeNull.contains("siret")) {
            lstfieldsToBeNull.add("siret");
        }

        if (lstfieldsToBeNull.size() == AnnuaireSiretFields.values().length) {
            addressLineDTO.setEtablissement(null);
        } else {
            setFieldsToNull(addressLineDTO.getEtablissement(), lstfieldsToBeNull);
        }


        lstfieldsToBeNull =
            Arrays
                .stream(AnnuaireSirenFields.values())
                .map(Object::toString)
                .filter(el -> !fieldToReturn.contains(el))
                .collect(Collectors.toList());
        if (!lstfieldsToBeNull.contains("siren")) {
            lstfieldsToBeNull.add("siren");
        }

        if (lstfieldsToBeNull.size() == AnnuaireSirenFields.values().length) {
            addressLineDTO.setUniteLegale(null);
        } else {
            setFieldsToNull(addressLineDTO.getUniteLegale(), lstfieldsToBeNull);
        }


        return addressLineDTO;
    }


    private <T> void setFieldsToNull(T dto, List<String> lstfieldsToBeNull) {
        lstfieldsToBeNull.forEach(field -> {
            try {
                Field prop = dto.getClass().getDeclaredField(field);
                prop.setAccessible(true);
                prop.set(dto, null);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException("Technical error; contact your system administrator");
            }
        });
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
}

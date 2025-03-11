package com.generix.legalreferential.service.mapper.annuaire;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireSirenWithOutSirenDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireSirenFields;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSirenResponse;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.generix.legalreferential.service.dto.custom.response.HistorisationResponse;
import org.springframework.stereotype.Service;

/**
 * Mapper for the entity {@link Siren} and its DTO called {@link AnnuaireSirenResponse}.
 * <p>
 * Normal mappers are generated using MapStruct, this one is hand-coded as MapStruct support is
 * still in beta, and requires a manual step with an IDE.
 */

@Service
public class AnnuaireSirenMapper {

    public AnnuaireSirenResponse sirenToAnnuaireSirenDTO(Siren siren) {
        if (null != siren) {
            return elaborateAnnuaireSirenDTO(siren);
        } else {
            return null;
        }
    }

    public AnnuaireSirenWithOutSirenDTO sirenToAnnuaireSirenWithOutSirenDTO(Siren siren) {
        if (null != siren) {
            return elaborateAnnuaireSirenWithOutSirenDTO(siren);
        } else {
            return null;
        }
    }

    private AnnuaireSirenWithOutSirenDTO elaborateAnnuaireSirenWithOutSirenDTO(Siren siren) {
        AnnuaireSirenWithOutSirenDTO annuaireSirenDTO = new AnnuaireSirenWithOutSirenDTO();
        annuaireSirenDTO.setRaisonSociale(siren.getCompanyName());
        annuaireSirenDTO.setTypeEntite(siren.getEntityType());
        annuaireSirenDTO.setEtatAdministratif(siren.getStatus());
        return annuaireSirenDTO;
    }

    public AnnuaireSirenResponse sirenToAnnuaireSirenDTO(Siren siren, List<String> fieldToReturn) {
        AnnuaireSirenResponse sirenDTO = this.sirenToAnnuaireSirenDTO(siren);
        List<String> lstfieldsToBeNull = Arrays
            .stream(AnnuaireSirenFields.values())
            .map(el -> el.toString())
            .filter(el -> !fieldToReturn.contains(el))
            .collect(Collectors.toList());
        lstfieldsToBeNull.forEach(el -> {
            Field prop = null;
            try {
                prop = sirenDTO.getClass().getDeclaredField(el);
                prop.setAccessible(true);
                prop.set(sirenDTO, null);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException("Technical error; contact your system administrator");
            }
        });
        return sirenDTO;
    }

    private AnnuaireSirenResponse elaborateAnnuaireSirenDTO(Siren siren) {
        AnnuaireSirenResponse annuaireSirenDTO = new AnnuaireSirenResponse();
        annuaireSirenDTO.setSiren(siren.getSiren());
        annuaireSirenDTO.setRaisonSociale(siren.getCompanyName());
        annuaireSirenDTO.setTypeEntite(siren.getEntityType());
        annuaireSirenDTO.setEtatAdministratif(siren.getStatus());
        HistorisationResponse historisation = new HistorisationResponse();
        historisation.setIdInstance(siren.getInstanceID());
        annuaireSirenDTO.setHistorisation(historisation);
        return annuaireSirenDTO;
    }
}

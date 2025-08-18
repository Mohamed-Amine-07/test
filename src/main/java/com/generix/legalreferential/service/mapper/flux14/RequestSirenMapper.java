package com.generix.legalreferential.service.mapper.flux14;

import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.*;
import org.mapstruct.*;

/**
 * Mapper for mapping {@link RequestFlux14SirenDTO} to {@link SirenDTO}.
 */
@Mapper(componentModel = "spring")
public interface RequestSirenMapper {
    @Mapping(source = "idInstance", target = "instanceID")
    @Mapping(source = "statut", target = "status")
    @Mapping(source = "siren", target = "siren")
    @Mapping(source = "raisonSociale", target = "companyName")
    @Mapping(source = "typeEntite", target = "entityType", qualifiedByName = "mapTypeEntite")
    SirenDTO toSirenDTO(RequestFlux14SirenDTO requestFlux14SirenDTO);

    /**
     * Custom mapping method to transform TypeEntiteDestinataireFlux14DTO to TypeEntiteDestinataire.
     */
    @Named("mapTypeEntite")
    default TypeEntiteDestinataire mapTypeEntite(TypeEntiteDestinataireFlux14DTO typeEntite) {
        if (typeEntite == null) {
            return null;
        }

        switch (typeEntite) {
            case P:
                return TypeEntiteDestinataire.PUBLIQUE;
            case A:
                return TypeEntiteDestinataire.ASSUJETTI;
            default:
                return null;
        }
    }
}

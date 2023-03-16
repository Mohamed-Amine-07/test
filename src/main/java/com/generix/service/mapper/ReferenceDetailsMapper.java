package com.generix.service.mapper;

import com.generix.domain.RecipientRoutingCode;
import com.generix.domain.RecipientSiren;
import com.generix.domain.RecipientSiret;
import com.generix.domain.ReferenceDetails;
import com.generix.service.dto.RecipientRoutingCodeDTO;
import com.generix.service.dto.RecipientSirenDTO;
import com.generix.service.dto.RecipientSiretDTO;
import com.generix.service.dto.ReferenceDetailsDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ReferenceDetails} and its DTO {@link ReferenceDetailsDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReferenceDetailsMapper extends EntityMapper<ReferenceDetailsDTO, ReferenceDetails> {
    @Mapping(target = "recipientRoutingCode", source = "recipientRoutingCode", qualifiedByName = "recipientRoutingCodeId")
    @Mapping(target = "recipientSirenDetails", source = "recipientSirenDetails", qualifiedByName = "recipientSirenId")
    @Mapping(target = "recipientSiretDetails", source = "recipientSiretDetails", qualifiedByName = "recipientSiretId")
    ReferenceDetailsDTO toDto(ReferenceDetails s);

    @Named("recipientRoutingCodeId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    public static RecipientRoutingCodeDTO toDtoRecipientRoutingCodeId(RecipientRoutingCode recipientRoutingCode) {
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = new RecipientRoutingCodeDTO();
        if (recipientRoutingCode != null) {
            recipientRoutingCodeDTO.setId(recipientRoutingCode.getId());
            recipientRoutingCodeDTO.setCodeRoutageDestinataire(recipientRoutingCode.getCodeRoutageDestinataire());
            recipientRoutingCodeDTO.setTypeCodeRoutageDestinataire(recipientRoutingCode.getTypeCodeRoutageDestinataire());
            recipientRoutingCodeDTO.setLibelleCodeRoutageDestinataire(recipientRoutingCode.getLibelleCodeRoutageDestinataire());
        }
        return recipientRoutingCodeDTO;
    }

    @Named("recipientSirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    public static RecipientSirenDTO toDtoRecipientSirenId(RecipientSiren recipientSiren) {
        RecipientSirenDTO recipientSirenDTO = new RecipientSirenDTO();
        if (recipientSiren != null) {
            recipientSirenDTO.setId(recipientSiren.getId());
            recipientSirenDTO.setRaisonSocialeDestinataire(recipientSiren.getRaisonSocialeDestinataire());
            recipientSirenDTO.setSirenDestinataire(recipientSiren.getSirenDestinataire());
            recipientSirenDTO.setIdentifiantLigneAdressage(recipientSiren.getIdentifiantLigneAdressage());
            recipientSirenDTO.setTypeEntiteDestinataire(recipientSiren.getTypeEntiteDestinataire());
        }
        return recipientSirenDTO;
    }

    @Named("recipientSiretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    public static RecipientSiretDTO toDtoRecipientSiretId(RecipientSiret recipientSiret) {
        RecipientSiretDTO recipientSiretDTO = new RecipientSiretDTO();
        if (recipientSiret != null) {
            recipientSiretDTO.setId(recipientSiret.getId());
            recipientSiretDTO.setSiretDestinataire(recipientSiret.getSiretDestinataire());
        }
        return recipientSiretDTO;
    }
}

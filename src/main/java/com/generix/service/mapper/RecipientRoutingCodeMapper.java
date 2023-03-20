package com.generix.service.mapper;

import com.generix.domain.*;
import com.generix.service.dto.*;
import java.util.*;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RecipientRoutingCode} and its DTO {@link RecipientRoutingCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface RecipientRoutingCodeMapper extends EntityMapper<RecipientRoutingCodeDTO, RecipientRoutingCode> {
    @Mapping(target = "recipientSiret", source = "recipientSiret", qualifiedByName = "recipientSiretId")
    @Mapping(target = "referenceDetails", source = "referenceDetails", qualifiedByName = "ReferenceDetailsId")
    RecipientRoutingCodeDTO toDto(RecipientRoutingCode s);

    @Named("recipientSiretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    public static RecipientSiretDTO toDtoRecipientSiretId(RecipientSiret recipientSiret) {
        RecipientSiretDTO recipientSiretDTO = new RecipientSiretDTO();
        if (recipientSiret != null) {
            recipientSiretDTO.setId(recipientSiret.getId());
        }
        return recipientSiretDTO;
    }

    @Named("ReferenceDetailsId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    public static ReferenceDetailsDTO toDtoReferenceDetailsId(ReferenceDetails referenceDetails) {
        ReferenceDetailsDTO referenceDetailDTO = new ReferenceDetailsDTO();
        if (referenceDetails != null) {
            referenceDetailDTO.setDateDebutUtilisation(referenceDetails.getDateDebutUtilisation());
            referenceDetailDTO.setIdentifiantDestinatairePdp(referenceDetails.getIdentifiantDestinatairePdp());
            referenceDetailDTO.setIdentifiantDestinatairePdp(referenceDetails.getIdentifiantDestinatairePdp());
            referenceDetailDTO.setStatutLigneFacturation(referenceDetails.getStatutLigneFacturation());
        }
        return referenceDetailDTO;
    }
}

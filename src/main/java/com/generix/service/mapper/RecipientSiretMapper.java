package com.generix.service.mapper;

import com.generix.domain.*;
import com.generix.service.dto.*;
import java.util.*;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RecipientSiret} and its DTO {@link RecipientSiretDTO}.
 */
@Mapper(componentModel = "spring")
public interface RecipientSiretMapper extends EntityMapper<RecipientSiretDTO, RecipientSiret> {
    @Mapping(target = "recipientSiren", source = "recipientSiren", qualifiedByName = "recipientSirenId")
    @Mapping(target = "referenceDetails", source = "referenceDetails", qualifiedByName = "ReferenceDetailsId")
    RecipientSiretDTO toDto(RecipientSiret s);

    @Named("recipientSirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientSirenDTO toDtoRecipientSirenId(RecipientSiren recipientSiren);

    @Named("RecipientRoutingCodesId")
    @BeanMapping(ignoreByDefault = true)
    public static Set<RecipientRoutingCodeDTO> toDtoRecipientRoutingCodeId(Set<RecipientRoutingCode> recipientRoutingCodes) {
        Set<RecipientRoutingCodeDTO> recipientRoutingCodeDTOS = new HashSet<>();
        recipientRoutingCodes.forEach(recipientRoutingCode -> {
            RecipientRoutingCodeDTO recipientRoutingCodeDTO = new RecipientRoutingCodeDTO();
            if (recipientRoutingCode != null) {
                recipientRoutingCodeDTO.setReferenceDetails(
                    RecipientRoutingCodeMapper.toDtoReferenceDetailsId(recipientRoutingCode.getReferenceDetails())
                );
            }
            recipientRoutingCodeDTOS.add(recipientRoutingCodeDTO);
        });
        return recipientRoutingCodeDTOS;
    }

    @Named("ReferenceDetailsId")
    @BeanMapping(ignoreByDefault = true)
    public static Set<ReferenceDetailsDTO> toDtoReferenceDetailsId(Set<ReferenceDetails> referenceDetails) {
        Set<ReferenceDetailsDTO> referenceDetailsDTOS = new HashSet<>();
        referenceDetails.forEach(referenceDetail -> {
            ReferenceDetailsDTO referenceDetailDTO = new ReferenceDetailsDTO();
            if (referenceDetails != null) {
                referenceDetailDTO.setDateDebutUtilisation(referenceDetail.getDateDebutUtilisation());
                referenceDetailDTO.setIdentifiantDestinatairePdp(referenceDetail.getIdentifiantDestinatairePdp());
                referenceDetailDTO.setIdentifiantDestinatairePdp(referenceDetail.getIdentifiantDestinatairePdp());
                referenceDetailDTO.setStatutLigneFacturation(referenceDetail.getStatutLigneFacturation());
            }
            referenceDetailsDTOS.add(referenceDetailDTO);
        });
        return referenceDetailsDTOS;
    }
}

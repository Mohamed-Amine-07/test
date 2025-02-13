package com.generix.legalreferential.service.mapper.flux13;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.DemandeResponseDTO;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
import java.util.Collections;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * Mapper for the DTO {@link TrackingDTO} and  {@link DemandeResponseDtoMapper}.
 */

@Mapper(componentModel = "spring")
public interface DemandeResponseDtoMapper {
    @Named("blobToList")
    default List<AnnuaireActualisationRequestDTO> blobToList(Blob blob) {
        if (blob == null) {
            return Collections.emptyList();
        }
        try {
            String json = new String(blob.getBytes(1, (int) blob.length()), StandardCharsets.UTF_8);
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert Blob to List<AnnuaireActualisationRequestDTO>", e);
        }
    }

    @Mapping(source = "comment", target = "commentaire")
    @Mapping(source = "requestStatus", target = "etatDemande")
    @Mapping(source = "requestContent", target = "contenu", qualifiedByName = "blobToList")
    @Mapping(source = "requestDate", target = "dateDepot", dateFormat = Patterns.DEFAULT_DATE_FORMAT)
    @Mapping(source = "requestId", target = "idRequete")
    DemandeResponseDTO toDemandeResponseDTO(TrackingDTO trackingDTO);
}

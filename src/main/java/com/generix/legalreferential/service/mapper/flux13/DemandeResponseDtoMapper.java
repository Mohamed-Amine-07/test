package com.generix.legalreferential.service.mapper.flux13;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.DemandeResponseDTO;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * Mapper for the DTO {@link TrackingDTO} and  {@link DemandeResponseDtoMapper}.
 */

@Mapper(componentModel = "spring")
public interface DemandeResponseDtoMapper {
    /**
     * Converts a {@link Blob} object to an {@link AnnuaireActualisationRequestDTO} instance.
     *
     * @param blob the {@link Blob} to be converted; can be {@code null}
     * @return an {@link AnnuaireActualisationRequestDTO} object if conversion is successful,
     *         or {@code null} if the input blob is {@code null}
     * @throws RuntimeException if there is an error during conversion, such as reading the blob
     *                          or deserializing the JSON content
     */
    @Named("blobToAnnuaireActualisationRequestDTO")
    default AnnuaireActualisationRequestDTO blobToAnnuaireActualisationRequestDTO(Blob blob) {
        if (blob == null) {
            return null;
        }
        try {
            byte[] bytes = blob.getBytes(1, (int) blob.length());
            String json = new String(bytes, StandardCharsets.UTF_8);
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(json, AnnuaireActualisationRequestDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert Blob to AnnuaireActualisationRequestDTO", e);
        }
    }

    /**
     * Converts a TrackingDTO to a DemandeResponseDTO.
     *
     * @param trackingDTO The TrackingDTO object to be mapped.
     * @return The corresponding DemandeResponseDTO object.
     */
    @Mapping(source = "comment", target = "commentaire")
    @Mapping(source = "updatedDate", target = "dateMajEtat", dateFormat = Patterns.DEFAULT_DATE_FORMAT)
    @Mapping(source = "requestStatus", target = "etatDemande")
    @Mapping(source = "requestContent", target = "contenu", qualifiedByName = "blobToAnnuaireActualisationRequestDTO")
    @Mapping(source = "requestDate", target = "dateDepot", dateFormat = Patterns.DEFAULT_DATE_FORMAT)
    @Mapping(source = "requestId", target = "idRequete")
    DemandeResponseDTO toDemandeResponseDTO(TrackingDTO trackingDTO);

    /**
     * Converts a list of TrackingDTO to a list of DemandeResponseDTO.
     *
     * @param trackingDTOList The list of TrackingDTO objects.
     * @return The corresponding list of DemandeResponseDTO objects.
     */
    List<DemandeResponseDTO> toDemandeResponseDTOList(List<TrackingDTO> trackingDTOList);
}

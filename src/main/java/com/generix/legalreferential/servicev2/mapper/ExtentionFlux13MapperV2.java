package com.generix.legalreferential.servicev2.mapper;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import com.generix.legalreferential.dtov2.annuaire.BatchImport;
import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.enumeration.StatutFlux13;
import com.generix.legalreferential.service.dto.TrackingDTO;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ExtentionFlux13MapperV2 {
    @Named("blobToBatchImportContent")
    default BatchImportContent blobToBatchImportContent(byte[] bytes, @Context ObjectMapper objectMapper) {
        if (bytes == null) {
            return null;
        }
        try {
            String json = new String(bytes, StandardCharsets.UTF_8);
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            return objectMapper.readValue(json, BatchImportContent.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert Blob to BatchImportContent", e);
        }
    }

    @Named("requestStatusToEtatDemande")
    default StatutFlux13 requestStatusToEtatDemande(Flux13RequestStatus requestStatus) {
        if (requestStatus == null) {
            return null;
        }
        try {
            return StatutFlux13.fromValue(requestStatus.name());
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert requestStatus To EtatDemande", e);
        }
    }

    /**
     * Maps a {@link TrackingDTO} object to a {@link BatchImport} object.
     * <p>
     * This method maps the following fields:
     * <ul>
     *   <li>{@code comment} → {@code commentaire}</li>
     *   <li>{@code updatedDate} → {@code dateMajEtat} (formatted using {@link Patterns#DEFAULT_DATE_FORMAT})</li>
     *   <li>{@code requestStatus} → {@code etatDemande} (via {@code requestStatusToEtatDemande})</li>
     *   <li>{@code requestContent} (as JSON {@code byte[]}) → {@code contenu} (deserialized using {@link ObjectMapper})</li>
     *   <li>{@code requestDate} → {@code dateDepot} (formatted using {@link Patterns#DEFAULT_DATE_FORMAT})</li>
     *   <li>{@code requestId} → {@code idRequete}</li>
     * </ul>
     *
     * @param trackingDTO     the source {@link TrackingDTO} to map from
     * @param objectMapper    the {@link ObjectMapper} used to deserialize {@code requestContent} into {@code contenu}
     * @return the mapped {@link BatchImport} object
     */
    @Mapping(source = "comment", target = "commentaire")
    @Mapping(source = "updatedDate", target = "dateMajEtat", dateFormat = Patterns.DEFAULT_DATE_FORMAT)
    @Mapping(source = "requestStatus", target = "etatDemande", qualifiedByName = "requestStatusToEtatDemande")
    @Mapping(source = "requestContent", target = "contenu", qualifiedByName = "blobToBatchImportContent")
    @Mapping(source = "requestDate", target = "dateDepot", dateFormat = Patterns.DEFAULT_DATE_FORMAT)
    @Mapping(source = "requestId", target = "idRequete")
    BatchImport toBatchImport(TrackingDTO trackingDTO, @Context ObjectMapper objectMapper);

    /**
     * Maps a list of {@link TrackingDTO} objects to a list of {@link BatchImport} objects.
     * <p>
     * Each {@link TrackingDTO} in the input list is mapped using {@link #toBatchImport(TrackingDTO, ObjectMapper)}.
     *
     * @param trackingDTOList the list of {@link TrackingDTO} objects to map
     * @param objectMapper    the {@link ObjectMapper} used to deserialize each {@code requestContent}
     * @return the list of mapped {@link BatchImport} objects
     */
    List<BatchImport> toBatchImportList(List<TrackingDTO> trackingDTOList, @Context ObjectMapper objectMapper);
}

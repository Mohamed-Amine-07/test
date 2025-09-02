package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Response DTO for Flux 14 Integration tracking
 */
@Schema(description = "Response for Flux 14 integration tracking")
public class TrackingFlux14Response {

    @JsonProperty("id")
    @Schema(description = "ID de l'intégration", example = "1")
    private Long id;

    @JsonProperty("message")
    @Schema(description = "Message de confirmation", example = "Intégration enregistrée avec succès")
    private String message;

    public TrackingFlux14Response() {}

    public TrackingFlux14Response(Long id, String message) {
        this.id = id;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "TrackingFlux14Response{" + "id=" + id + ", message='" + message + '\'' + '}';
    }
}

package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import com.generix.legalreferential.service.dto.validation.SirenNumberConstraint;
import java.io.Serializable;
import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.UUID;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class TrackingDTO implements Serializable {

    private static final long serialVersionUID = 5817086444367908478L;

    private UUID requestId;

    @NotNull
    private LocalDateTime requestDate;

    @NotNull
    @SirenNumberConstraint
    private String requesterSiren;

    @NotNull
    private Blob requestContent;

    @NotNull
    private Flux13RequestStatus requestStatus;

    @Size(max = 255)
    private String comment;

    public UUID getRequestId() {
        return requestId;
    }

    public void setRequestId(UUID requestId) {
        this.requestId = requestId;
    }

    public LocalDateTime getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDateTime requestDate) {
        this.requestDate = requestDate;
    }

    public String getRequesterSiren() {
        return requesterSiren;
    }

    public void setRequesterSiren(String requesterSiren) {
        this.requesterSiren = requesterSiren;
    }

    public Blob getRequestContent() {
        return requestContent;
    }

    public void setRequestContent(Blob requestContent) {
        this.requestContent = requestContent;
    }

    public Flux13RequestStatus getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(Flux13RequestStatus requestStatus) {
        this.requestStatus = requestStatus;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public TrackingDTO() {}

    public TrackingDTO(
        UUID requestId,
        LocalDateTime requestDate,
        String requesterSiren,
        Blob requestContent,
        Flux13RequestStatus requestStatus
    ) {
        this.requestId = requestId;
        this.requestDate = requestDate;
        this.requesterSiren = requesterSiren;
        this.requestContent = requestContent;
        this.requestStatus = requestStatus;
    }

    public TrackingDTO(LocalDateTime requestDate, String requesterSiren, Blob requestContent, Flux13RequestStatus requestStatus) {
        this.requestDate = requestDate;
        this.requesterSiren = requesterSiren;
        this.requestContent = requestContent;
        this.requestStatus = requestStatus;
    }

    public TrackingDTO(
        UUID requestId,
        LocalDateTime requestDate,
        String requesterSiren,
        Blob requestContent,
        Flux13RequestStatus requestStatus,
        String comment
    ) {
        this.requestId = requestId;
        this.requestDate = requestDate;
        this.requesterSiren = requesterSiren;
        this.requestContent = requestContent;
        this.requestStatus = requestStatus;
        this.comment = comment;
    }

    @Override
    public String toString() {
        return (
            "TrackingDTO{" +
            "requestId=" +
            getRequestId() +
            ", requestDate=" +
            getRequestDate() +
            ", requesterSiren='" +
            getRequesterSiren() +
            "'" +
            ", requestStatus=" +
            getRequestStatus() +
            ", comment='" +
            getComment() +
            "'" +
            "}"
        );
    }
}

package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import com.generix.legalreferential.domain.validation.SirenNumberConstraint;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public class TrackingDTO implements Serializable {

    private static final long serialVersionUID = 5817086444367908478L;

    private UUID requestId;

    @NotNull
    private LocalDateTime requestDate;

    @NotNull
    @SirenNumberConstraint
    private String requesterSiren;

    @NotNull
    private byte[] requestContent;

    private LocalDateTime updatedDate;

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

    public byte[] getRequestContent() {
        return requestContent;
    }

    public void setRequestContent(byte[] requestContent) {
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

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    public TrackingDTO() {}

    public TrackingDTO(LocalDateTime requestDate, String requesterSiren, byte[] requestContent, Flux13RequestStatus requestStatus) {
        this.requestDate = requestDate;
        this.requesterSiren = requesterSiren;
        this.requestContent = requestContent;
        this.requestStatus = requestStatus;
    }

    @Override
    public String toString() {
        return (
            "TrackingDTO{" +
            "requestId=" +
            requestId +
            ", requestDate=" +
            requestDate +
            ", requesterSiren='" +
            requesterSiren +
            '\'' +
            ", requestContent=" +
            requestContent +
            ", updatedDate=" +
            updatedDate +
            ", requestStatus=" +
            requestStatus +
            ", comment='" +
            comment +
            '\'' +
            '}'
        );
    }
}

package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.RequestStatus;
import java.io.Serializable;
import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class TrackingDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long requestId;

    @NotNull
    private LocalDateTime requestDate;

    @NotNull
    @Size(max = 14)
    private String requesterSiren;

    private Blob requestContent;

    @NotNull
    private RequestStatus requestStatus;

    @Size(max = 255)
    private String comment;

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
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

    public RequestStatus getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(RequestStatus requestStatus) {
        this.requestStatus = requestStatus;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TrackingDTO)) {
            return false;
        }

        TrackingDTO trackingDTO = (TrackingDTO) o;
        if (this.requestId == null) {
            return false;
        }
        return Objects.equals(this.requestId, trackingDTO.requestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.requestId);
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

package com.generix.legalreferential.domain;

import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import com.generix.legalreferential.service.dto.validation.SirenNumberConstraint;
import java.io.Serializable;
import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.UUID;
import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.hibernate.annotations.GenericGenerator;

/**
 * A Tracking entity.
 */
@Entity
@Table(name = "tracking")
public class Tracking implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "request_id", updatable = false, nullable = false)
    private UUID requestId;

    @NotNull
    @Column(name = "request_date")
    private LocalDateTime requestDate;

    @NotNull
    @SirenNumberConstraint
    private String requesterSiren;

    @Lob
    @Column(name = "request_content")
    private Blob requestContent;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "request_status", length = 20)
    private Flux13RequestStatus requestStatus;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Size(max = 255)
    @Column(name = "comment", length = 255)
    private String comment;

    // Getters and Setters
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

    public void setRequestStatus(Flux13RequestStatus flux13RequestStatus) {
        this.requestStatus = flux13RequestStatus;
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

    @Override
    public String toString() {
        return (
            "Tracking{" +
            "requestId=" +
            requestId +
            ", requestDate=" +
            requestDate +
            ", requesterSiren='" +
            requesterSiren +
            '\'' +
            ", requestContent=" +
            requestContent +
            ", requestStatus=" +
            requestStatus +
            ", updatedDate=" +
            updatedDate +
            ", comment='" +
            comment +
            '\'' +
            '}'
        );
    }
}

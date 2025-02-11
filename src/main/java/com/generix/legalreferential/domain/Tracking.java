package com.generix.legalreferential.domain;

import com.generix.legalreferential.domain.enumeration.RequestStatus;
import com.generix.legalreferential.service.dto.validation.SirenNumberConstraint;
import java.io.Serializable;
import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.UUID;
import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;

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
    private RequestStatus requestStatus;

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

    // Override equals and hashCode

    //    @Override
    //    public boolean equals(Object o) {
    //        if (this == o) return true;
    //        if (o == null || getClass() != o.getClass()) return false;
    //        Tracking tracking = (Tracking) o;
    //        return Objects.equals(requestId, tracking.requestId);
    //    }
    //
    //    @Override
    //    public int hashCode() {
    //        return Objects.hash(requestId);
    //    }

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
            (requestContent != null ? "[BLOB]" : "null") +
            ", requestStatus=" +
            requestStatus +
            ", comment='" +
            comment +
            '\'' +
            '}'
        );
    }
}

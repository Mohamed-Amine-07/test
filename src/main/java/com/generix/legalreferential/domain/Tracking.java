package com.generix.legalreferential.domain;

import com.generix.legalreferential.domain.enumeration.RequestStatus;
import java.io.Serializable;
import java.sql.Blob;
import java.time.LocalDateTime;
import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Tracking entity.
 */
@Entity
@Table(name = "tracking")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Tracking implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id", nullable = false, unique = true)
    private Long requestId;

    @NotNull
    @Column(name = "request_date", nullable = false)
    private LocalDateTime requestDate;

    @NotNull
    @Size(max = 14)
    @Column(name = "requester_siren", length = 14, nullable = false)
    private String requesterSiren;

    @Lob
    @Column(name = "request_content")
    private Blob requestContent;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "request_status", length = 20, nullable = false)
    private RequestStatus requestStatus;

    @Size(max = 255)
    @Column(name = "comment", length = 255)
    private String comment;

    // Getters and Setters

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

    // Override equals and hashCode

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tracking)) {
            return false;
        }
        return requestId != null && requestId.equals(((Tracking) o).requestId);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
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

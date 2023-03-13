package com.generix.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.generix.domain.RecipientSiret} entity. This class is used
 * in {@link com.generix.web.rest.RecipientSiretResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /recipient-sirets?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FullReferenceDetailsCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private StringFilter siretDestinataire;

    public FullReferenceDetailsCriteria() {}

    public FullReferenceDetailsCriteria(FullReferenceDetailsCriteria other) {
        this.siretDestinataire = other.siretDestinataire == null ? null : other.siretDestinataire.copy();
    }

    @Override
    public FullReferenceDetailsCriteria copy() {
        return new FullReferenceDetailsCriteria(this);
    }

    public StringFilter getSiretDestinataire() {
        return siretDestinataire;
    }

    public StringFilter siretDestinataire() {
        if (siretDestinataire == null) {
            siretDestinataire = new StringFilter();
        }
        return siretDestinataire;
    }

    public void setSiretDestinataire(StringFilter siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final FullReferenceDetailsCriteria that = (FullReferenceDetailsCriteria) o;
        return (Objects.equals(siretDestinataire, that.siretDestinataire));
    }

    @Override
    public int hashCode() {
        return Objects.hash(siretDestinataire);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FullReferenceDetailsCriteria{" +
            (siretDestinataire != null ? "siretDestinataire=" + siretDestinataire + ", " : "")+
            "}";
    }
}

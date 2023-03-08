package com.byzaneo.generix.service.criteria;

import com.byzaneo.generix.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.byzaneo.generix.domain.RecipientSiren} entity. This class is used
 * in {@link com.byzaneo.generix.web.rest.RecipientSirenResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /recipient-sirens?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientSirenCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TypeEntiteDestinataire
     */
    public static class TypeEntiteDestinataireFilter extends Filter<TypeEntiteDestinataire> {

        public TypeEntiteDestinataireFilter() {}

        public TypeEntiteDestinataireFilter(TypeEntiteDestinataireFilter filter) {
            super(filter);
        }

        @Override
        public TypeEntiteDestinataireFilter copy() {
            return new TypeEntiteDestinataireFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter identifiantLigneAdressage;

    private StringFilter sirenDestinataire;

    private StringFilter raisonSocialeDestinataire;

    private TypeEntiteDestinataireFilter typeEntiteDestinataire;

    private InstantFilter modificationDate;

    private LongFilter recipientSiretId;

    private Boolean distinct;

    public RecipientSirenCriteria() {}

    public RecipientSirenCriteria(RecipientSirenCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.identifiantLigneAdressage = other.identifiantLigneAdressage == null ? null : other.identifiantLigneAdressage.copy();
        this.sirenDestinataire = other.sirenDestinataire == null ? null : other.sirenDestinataire.copy();
        this.raisonSocialeDestinataire = other.raisonSocialeDestinataire == null ? null : other.raisonSocialeDestinataire.copy();
        this.typeEntiteDestinataire = other.typeEntiteDestinataire == null ? null : other.typeEntiteDestinataire.copy();
        this.modificationDate = other.modificationDate == null ? null : other.modificationDate.copy();
        this.recipientSiretId = other.recipientSiretId == null ? null : other.recipientSiretId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public RecipientSirenCriteria copy() {
        return new RecipientSirenCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getIdentifiantLigneAdressage() {
        return identifiantLigneAdressage;
    }

    public StringFilter identifiantLigneAdressage() {
        if (identifiantLigneAdressage == null) {
            identifiantLigneAdressage = new StringFilter();
        }
        return identifiantLigneAdressage;
    }

    public void setIdentifiantLigneAdressage(StringFilter identifiantLigneAdressage) {
        this.identifiantLigneAdressage = identifiantLigneAdressage;
    }

    public StringFilter getSirenDestinataire() {
        return sirenDestinataire;
    }

    public StringFilter sirenDestinataire() {
        if (sirenDestinataire == null) {
            sirenDestinataire = new StringFilter();
        }
        return sirenDestinataire;
    }

    public void setSirenDestinataire(StringFilter sirenDestinataire) {
        this.sirenDestinataire = sirenDestinataire;
    }

    public StringFilter getRaisonSocialeDestinataire() {
        return raisonSocialeDestinataire;
    }

    public StringFilter raisonSocialeDestinataire() {
        if (raisonSocialeDestinataire == null) {
            raisonSocialeDestinataire = new StringFilter();
        }
        return raisonSocialeDestinataire;
    }

    public void setRaisonSocialeDestinataire(StringFilter raisonSocialeDestinataire) {
        this.raisonSocialeDestinataire = raisonSocialeDestinataire;
    }

    public TypeEntiteDestinataireFilter getTypeEntiteDestinataire() {
        return typeEntiteDestinataire;
    }

    public TypeEntiteDestinataireFilter typeEntiteDestinataire() {
        if (typeEntiteDestinataire == null) {
            typeEntiteDestinataire = new TypeEntiteDestinataireFilter();
        }
        return typeEntiteDestinataire;
    }

    public void setTypeEntiteDestinataire(TypeEntiteDestinataireFilter typeEntiteDestinataire) {
        this.typeEntiteDestinataire = typeEntiteDestinataire;
    }

    public InstantFilter getModificationDate() {
        return modificationDate;
    }

    public InstantFilter modificationDate() {
        if (modificationDate == null) {
            modificationDate = new InstantFilter();
        }
        return modificationDate;
    }

    public void setModificationDate(InstantFilter modificationDate) {
        this.modificationDate = modificationDate;
    }

    public LongFilter getRecipientSiretId() {
        return recipientSiretId;
    }

    public LongFilter recipientSiretId() {
        if (recipientSiretId == null) {
            recipientSiretId = new LongFilter();
        }
        return recipientSiretId;
    }

    public void setRecipientSiretId(LongFilter recipientSiretId) {
        this.recipientSiretId = recipientSiretId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final RecipientSirenCriteria that = (RecipientSirenCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(identifiantLigneAdressage, that.identifiantLigneAdressage) &&
            Objects.equals(sirenDestinataire, that.sirenDestinataire) &&
            Objects.equals(raisonSocialeDestinataire, that.raisonSocialeDestinataire) &&
            Objects.equals(typeEntiteDestinataire, that.typeEntiteDestinataire) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(recipientSiretId, that.recipientSiretId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            identifiantLigneAdressage,
            sirenDestinataire,
            raisonSocialeDestinataire,
            typeEntiteDestinataire,
            modificationDate,
            recipientSiretId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientSirenCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (identifiantLigneAdressage != null ? "identifiantLigneAdressage=" + identifiantLigneAdressage + ", " : "") +
            (sirenDestinataire != null ? "sirenDestinataire=" + sirenDestinataire + ", " : "") +
            (raisonSocialeDestinataire != null ? "raisonSocialeDestinataire=" + raisonSocialeDestinataire + ", " : "") +
            (typeEntiteDestinataire != null ? "typeEntiteDestinataire=" + typeEntiteDestinataire + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (recipientSiretId != null ? "recipientSiretId=" + recipientSiretId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}

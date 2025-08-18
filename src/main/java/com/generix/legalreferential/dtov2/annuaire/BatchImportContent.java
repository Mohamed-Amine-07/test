package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * BatchImportContent
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BatchImportContent {

    @JsonProperty("codesRoutage")
    @Valid
    private List<CreateCodeRoutageBody> codesRoutage;

    @JsonProperty("lignesAdressage")
    @Valid
    private List<LigneAnnuaireEtendueBody> lignesAdressage;

    public BatchImportContent() {}

    public BatchImportContent(List<CreateCodeRoutageBody> codesRoutage, List<LigneAnnuaireEtendueBody> lignesAdressage) {
        this.codesRoutage = codesRoutage;
        this.lignesAdressage = lignesAdressage;
    }

    public BatchImportContent codesRoutage(List<CreateCodeRoutageBody> codesRoutage) {
        this.codesRoutage = codesRoutage;
        return this;
    }

    public BatchImportContent addCodesRoutageItem(CreateCodeRoutageBody codesRoutageItem) {
        if (this.codesRoutage == null) {
            this.codesRoutage = new ArrayList<>();
        }
        this.codesRoutage.add(codesRoutageItem);
        return this;
    }

    /**
     * Get codesRoutage
     * @return codesRoutage
     */
    @Valid
    @Schema(name = "codesRoutage", required = false)
    public List<CreateCodeRoutageBody> getCodesRoutage() {
        return codesRoutage;
    }

    public void setCodesRoutage(List<CreateCodeRoutageBody> codesRoutage) {
        this.codesRoutage = codesRoutage;
    }

    public BatchImportContent lignesAdressage(List<LigneAnnuaireEtendueBody> lignesAdressage) {
        this.lignesAdressage = lignesAdressage;
        return this;
    }

    public BatchImportContent addLignesAdressageItem(LigneAnnuaireEtendueBody lignesAdressageItem) {
        if (this.lignesAdressage == null) {
            this.lignesAdressage = new ArrayList<>();
        }
        this.lignesAdressage.add(lignesAdressageItem);
        return this;
    }

    /**
     * Get lignesAdressage
     * @return lignesAdressage
     */
    @Valid
    @Schema(name = "lignesAdressage", required = false)
    public List<LigneAnnuaireEtendueBody> getLignesAdressage() {
        return lignesAdressage;
    }

    public void setLignesAdressage(List<LigneAnnuaireEtendueBody> lignesAdressage) {
        this.lignesAdressage = lignesAdressage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BatchImportContent batchImportContent = (BatchImportContent) o;
        return (
            Objects.equals(this.codesRoutage, batchImportContent.codesRoutage) &&
            Objects.equals(this.lignesAdressage, batchImportContent.lignesAdressage)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(codesRoutage, lignesAdressage);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchImportContent {\n");
        sb.append("    codesRoutage: ").append(toIndentedString(codesRoutage)).append("\n");
        sb.append("    lignesAdressage: ").append(toIndentedString(lignesAdressage)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}

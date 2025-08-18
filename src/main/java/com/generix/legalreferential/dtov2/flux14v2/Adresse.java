package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

/**
 * Adresse
 */
@Schema(description = "Adresse")
public class Adresse {
    
    @Size(max = 255)
    @Schema(description = "Ligne d'adresse 1")
    private String ligneAdresse1;
    
    @Size(max = 255)
    @Schema(description = "Ligne d'adresse 2")
    private String ligneAdresse2;
    
    @Size(max = 255)
    @Schema(description = "Ligne d'adresse 3")
    private String ligneAdresse3;
    
    @Size(max = 255)
    @Schema(description = "Localité")
    private String localite;
    
    @Size(max = 10)
    @Schema(description = "Code postal")
    private String codePostal;
    
    @Size(max = 255)
    @Schema(description = "Subdivision du pays")
    private String subDivisionPays;
    
    @Schema(description = "Code pays ISO 3166-2")
    private String codePays;
    
    public Adresse() {}
    
    public String getLigneAdresse1() {
        return ligneAdresse1;
    }
    
    public void setLigneAdresse1(String ligneAdresse1) {
        this.ligneAdresse1 = ligneAdresse1;
    }
    
    public String getLigneAdresse2() {
        return ligneAdresse2;
    }
    
    public void setLigneAdresse2(String ligneAdresse2) {
        this.ligneAdresse2 = ligneAdresse2;
    }
    
    public String getLigneAdresse3() {
        return ligneAdresse3;
    }
    
    public void setLigneAdresse3(String ligneAdresse3) {
        this.ligneAdresse3 = ligneAdresse3;
    }
    
    public String getLocalite() {
        return localite;
    }
    
    public void setLocalite(String localite) {
        this.localite = localite;
    }
    
    public String getCodePostal() {
        return codePostal;
    }
    
    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }
    
    public String getSubDivisionPays() {
        return subDivisionPays;
    }
    
    public void setSubDivisionPays(String subDivisionPays) {
        this.subDivisionPays = subDivisionPays;
    }
    
    public String getCodePays() {
        return codePays;
    }
    
    public void setCodePays(String codePays) {
        this.codePays = codePays;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Adresse adresse = (Adresse) o;
        return ligneAdresse1 != null ? ligneAdresse1.equals(adresse.ligneAdresse1) : adresse.ligneAdresse1 == null;
    }
    
    @Override
    public int hashCode() {
        return ligneAdresse1 != null ? ligneAdresse1.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Adresse{" +
                "ligneAdresse1='" + ligneAdresse1 + '\'' +
                ", ligneAdresse2='" + ligneAdresse2 + '\'' +
                ", ligneAdresse3='" + ligneAdresse3 + '\'' +
                ", localite='" + localite + '\'' +
                ", codePostal='" + codePostal + '\'' +
                ", subDivisionPays='" + subDivisionPays + '\'' +
                ", codePays='" + codePays + '\'' +
                '}';
    }
}

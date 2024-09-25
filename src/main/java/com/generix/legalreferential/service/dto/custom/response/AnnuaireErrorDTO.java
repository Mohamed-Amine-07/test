package com.generix.legalreferential.service.dto.custom.response;

import java.io.Serializable;

public class AnnuaireErrorDTO implements Serializable {

    private static final long serialVersionUID = 2666555758471201401L;

    private String type;
    private String titre;
    private Integer statut;
    private String detail;
    private String instance;

    public AnnuaireErrorDTO() {}

    public AnnuaireErrorDTO(String type, String titre, Integer statut, String detail, String instance) {
        this.type = type;
        this.titre = titre;
        this.statut = statut;
        this.detail = detail;
        this.instance = instance;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitre() {
        return this.titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Integer getStatut() {
        return this.statut;
    }

    public void setStatut(Integer statut) {
        this.statut = statut;
    }

    public String getDetail() {
        return this.detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getInstance() {
        return this.instance;
    }

    public void setInstance(String instance) {
        this.instance = instance;
    }
}

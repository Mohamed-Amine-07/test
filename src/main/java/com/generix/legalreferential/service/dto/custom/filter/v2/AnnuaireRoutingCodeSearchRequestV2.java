package com.generix.legalreferential.service.dto.custom.filter.v2;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.service.dto.custom.filter.v1.*;
import java.io.*;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "filtres", "tris", "champs", "inclure", "limite", "ignorer" })
public class AnnuaireRoutingCodeSearchRequestV2 extends AnnuaireRoutingCodeFiltresDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = -4417867058260037837L;

    private List<String> champs;

    private List<String> inclure;

    public AnnuaireRoutingCodeSearchRequestV2() {
        super();
    }

    public AnnuaireRoutingCodeSearchRequestV2(
        FilterRoutingCodeRequestDTO filtres,
        List<RequestRoutingCodeTrisDTO> tris,
        Long limite,
        Long ignorer,
        List<String> champs,
        List<String> inclure
    ) {
        super(filtres, tris, limite, ignorer);
        this.champs = champs;
        this.inclure = inclure;
    }

    public List<String> getChamps() {
        return champs;
    }

    public void setChamps(List<String> champs) {
        this.champs = champs;
    }

    public List<String> getInclure() {
        return inclure;
    }

    public void setInclure(List<String> inclure) {
        this.inclure = inclure;
    }

    @Override
    public String toString() {
        return "AnnuaireRoutingCodeSearchDTOV2{" + "champs=" + champs + ", inclure=" + inclure + "} " + super.toString();
    }
}

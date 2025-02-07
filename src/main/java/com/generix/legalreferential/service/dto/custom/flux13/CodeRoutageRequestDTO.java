package com.generix.legalreferential.service.dto.custom.flux13;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CodeRoutageRequestDTO extends AnnuaireCodeRoutageRequest implements Serializable {

    private static final long serialVersionUID = 66116572605797969L;
}

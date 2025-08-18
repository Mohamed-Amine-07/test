package com.generix.legalreferential.service.dto.custom.flux13;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.request.v1.AnnuaireCodeRoutageCreateRequest;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CodeRoutageCreateRequestDTO extends AnnuaireCodeRoutageCreateRequest implements Serializable {

    private static final long serialVersionUID = 66116572605797969L;
}

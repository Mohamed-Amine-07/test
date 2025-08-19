package com.generix.legalreferential.servicev2.validation;

import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import com.generix.legalreferential.service.version.SiretService;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import java.util.List;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

@Component
public class ExtentionFlux13RoutingCodeValidator {

    private final SiretService siretService;

    public ExtentionFlux13RoutingCodeValidator(SiretService siretService) {
        this.siretService = siretService;
    }

    public void validate(CreateCodeRoutageBody obj, int index, List<CreateCodeRoutageBody> allCodes) {
        validateSiretExists(obj.getSiret(), index);
        validateDuplicateInList(obj, index, allCodes);
    }

    private void validateSiretExists(String siret, int index) {
        if (siretService.findLatestActiveSiret(siret).isEmpty()) {
            Flux13AlertException.addAlert(
                "SIRET_NOT_FOUND",
                field(index, "siret"),
                "Il n'existe pas de Siret actif avec la valeur siret donnée."
            );
        }
    }

    private void validateDuplicateInList(CreateCodeRoutageBody obj, int index, List<CreateCodeRoutageBody> allCodes) {
        long count = allCodes
            .stream()
            .filter(
                code ->
                    Objects.equals(code.getSiret(), obj.getSiret()) &&
                    Objects.equals(code.getIdentifiantRoutage(), obj.getIdentifiantRoutage())
            )
            .count();
        if (count > 1) {
            Flux13AlertException.addAlert(
                "ROUTING_CODE_DUPLICATE_FOR_SIRET_AND_IDENTIFIANT_ROUTAGE",
                field(index, ""),
                "Il existe déjà un autre RoutingCode dans la liste fourni avec le même siret et identifiantRoutage."
            );
        }
    }

    private String field(int index, String field) {
        return String.format("codesRoutage[%d]%s", index, StringUtils.isNotBlank(field) ? "." + field : "");
    }
}

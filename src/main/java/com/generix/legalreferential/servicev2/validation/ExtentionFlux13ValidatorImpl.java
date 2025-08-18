package com.generix.legalreferential.servicev2.validation;

import static java.lang.String.format;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.error.ErrorConstants;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.zalando.problem.Status;

@Service
public class ExtentionFlux13ValidatorImpl implements IExtentionFlux13Validator {

    private final ExtentionFlux13RoutingCodeValidator routingCodeValidator;
    private final ExtentionFlux13AddressLineValidator addressLineValidator;

    public ExtentionFlux13ValidatorImpl(
        ExtentionFlux13RoutingCodeValidator routingCodeValidator,
        ExtentionFlux13AddressLineValidator addressLineValidator
    ) {
        this.routingCodeValidator = routingCodeValidator;
        this.addressLineValidator = addressLineValidator;
    }

    /**
     * Validates the provided BatchImportContent DTO by performing specific validations on its routing codes and address lines content.
     *
     * @param dto the {@link BatchImportContent} object containing routing codes and address lines. If null, no validation will be
     *            performed.
     * @throws AnnuaireException if any validation rule is violated
     */
    @Override
    public void validateAnnuaireActualisationRequestDTO(BatchImportContent dto) {
        if (dto == null) return;

        if (dto == null || (CollectionUtils.isEmpty(dto.getCodesRoutage()) && CollectionUtils.isEmpty(dto.getLignesAdressage()))) {
            throw new AnnuaireException(
                "request_body_invalid_format",
                Status.BAD_REQUEST,
                "Le corps de la requête doit contenir soit des lignes d’adressage avec des codes de routage, soit uniquement des codes de routage, soit uniquement des lignes d’adressage.",
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }

        validateRoutingCodes(dto);
        validateAddressLines(dto);
    }

    private void validateRoutingCodes(BatchImportContent dto) {
        List<CreateCodeRoutageBody> codes = dto.getCodesRoutage();
        if (!CollectionUtils.isEmpty(codes)) {
            for (int i = 0; i < codes.size(); i++) {
                routingCodeValidator.validate(codes.get(i), i, codes);
            }
        }
    }

    private void validateAddressLines(BatchImportContent dto) {
        List<LigneAnnuaireEtendueBody> lines = dto.getLignesAdressage();
        if (!CollectionUtils.isEmpty(lines)) {
            for (int i = 0; i < lines.size(); i++) {
                addressLineValidator.validate(lines.get(i), i, dto);
            }
        }
    }
}

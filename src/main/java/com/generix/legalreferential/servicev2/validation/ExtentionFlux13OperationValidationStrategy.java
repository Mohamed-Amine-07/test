package com.generix.legalreferential.servicev2.validation;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;

public interface ExtentionFlux13OperationValidationStrategy {
    void validate(LigneAnnuaireEtendueBody obj, int index, BatchImportContent dto);
}

package com.generix.legalreferential.servicev2.validation;

import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExtentionFlux13OperationValidatorFactory {

    private final Map<OperationEnum, ExtentionFlux13OperationValidationStrategy> strategyMap;

    @Autowired
    public ExtentionFlux13OperationValidatorFactory(
        ExtentionFlux13CreationValidator creationValidator,
        ExtentionFlux13ModificationValidator modificationValidator,
        ExtentionFlux13AnnulationValidator annulationValidator
    ) {
        this.strategyMap = Map.of(
            OperationEnum.CREATION,
            creationValidator,
            OperationEnum.MODIFICATION,
            modificationValidator,
            OperationEnum.ANNULATION,
            annulationValidator
        );
    }

    public ExtentionFlux13OperationValidationStrategy getValidator(OperationEnum op) {
        return Optional.ofNullable(strategyMap.get(op)).orElseThrow(() -> new IllegalArgumentException("Unsupported operation: " + op));
    }
}

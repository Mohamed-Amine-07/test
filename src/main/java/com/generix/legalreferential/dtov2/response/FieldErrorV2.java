package com.generix.legalreferential.dtov2.response;

import com.generix.legalreferential.web.rest.errors.FieldErrorVM;
import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Field error DTO for v2 APIs
 */
public class FieldErrorV2 implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String objectName;
    private final String field;
    private final String message;

    public FieldErrorV2(String dto, String field, String message) {
        this.objectName = dto;
        this.field = field;
        this.message = message;
    }

    public String getObjectName() {
        return objectName;
    }

    public String getField() {
        return field;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "FieldErrorV2{" +
                "objectName='" + objectName + '\'' +
                ", field='" + field + '\'' +
                ", message='" + message + '\'' +
                '}';
    }

    /**
     * Convert from FieldErrorVM to FieldErrorV2
     */
    public static FieldErrorV2 fromFieldErrorVM(FieldErrorVM fieldErrorVM) {
        return new FieldErrorV2(
            fieldErrorVM.title(),
            fieldErrorVM.field(),
            fieldErrorVM.detail()
        );
    }

    /**
     * Convert a list of FieldErrorVM to FieldErrorV2
     */
    public static List<FieldErrorV2> fromFieldErrorVMList(List<FieldErrorVM> fieldErrorVMs) {
        if (fieldErrorVMs == null) {
            return null;
        }
        return fieldErrorVMs.stream()
            .map(FieldErrorV2::fromFieldErrorVM)
            .collect(Collectors.toList());
    }
}

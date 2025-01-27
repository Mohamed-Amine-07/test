package com.generix.legalreferential.service.dto.custom.response;

import org.springframework.http.HttpStatus;

public class ErrorResponseDTO {

    private String errorCode;
    private String errorMessage;

    public ErrorResponseDTO(HttpStatus status, String errorMessage) {
        this.errorCode = String.valueOf(status.value());
        this.errorMessage = errorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}

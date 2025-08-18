package com.generix.legalreferential.web.rest.errors;

import jakarta.annotation.Nonnull;
import org.springframework.http.*;
import org.springframework.lang.Nullable;
import org.springframework.web.server.ResponseStatusException;

public class ResponseStatusExceptionWithLanguage extends ResponseStatusException {
  private final String language;

  public ResponseStatusExceptionWithLanguage(@Nonnull HttpStatus status, @Nullable String language) {
    super(status);
    this.language = language;
  }

  @Override
  public HttpHeaders getHeaders() {
    HttpHeaders headers = new HttpHeaders();
    headers.add(HttpHeaders.CONTENT_LANGUAGE, language != null ? language : "fr");
    return headers;
  }
}

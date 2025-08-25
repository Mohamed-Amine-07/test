package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.web.rest.errors.ResponseStatusExceptionWithLanguage;
import java.util.Optional;
import org.springframework.http.*;
import org.springframework.lang.Nullable;
import org.springframework.web.context.request.NativeWebRequest;

/**
 * Variante personnalisée de ResponseUtil qui ajoute le header Content-Language.
 */
public final class AnnuaireResponseUtil {

  private AnnuaireResponseUtil() {
  }

  /**
   * Retourne une réponse avec le body s’il est présent, sinon déclenche une ResponseStatusException enrichie avec le header
   * Content-Language.
   *
   * @param maybeResponse  Objet optionnel à retourner
   * @param acceptLanguage Langue à inclure dans le header Content-Language (ex : "fr", "en")
   * @param <X>            Type du body
   * @return ResponseEntity 200 OK si présent, sinon exception 404 avec header Content-Language
   */
  public static <X> ResponseEntity<X> wrapOrNotFound(Optional<X> maybeResponse, @Nullable String acceptLanguage) {
    return maybeResponse
        .map(response -> {
          HttpHeaders headers = new HttpHeaders();
          headers.add(HttpHeaders.CONTENT_LANGUAGE, acceptLanguage != null ? acceptLanguage : "fr");
          return ResponseEntity.ok()
              .headers(headers)
              .body(response);
        })
        .orElseThrow(() -> new ResponseStatusExceptionWithLanguage(HttpStatus.NOT_FOUND, acceptLanguage));
  }

    /**
     * Creates HTTP headers, including the Content-Language.
     */
    public static HttpHeaders createHeaders(NativeWebRequest request) {
        HttpHeaders headers = new HttpHeaders();
        // Set Content-Language from Accept-Language, defaulting to "fr"
        headers.set(HttpHeaders.CONTENT_TYPE, "application/problem+json");
        String language = Optional.ofNullable(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE))
            .filter(s -> !s.isBlank())
            .orElse("fr");
        headers.set(HttpHeaders.CONTENT_LANGUAGE, language);
        return headers;
    }
}

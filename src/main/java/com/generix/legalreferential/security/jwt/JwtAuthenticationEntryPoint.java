package com.generix.legalreferential.security.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.tokenvalidator.check.error.TokenValidatorException;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

  /**
   * Commences an authentication scheme.
   * <p>
   * <code>ExceptionTranslationFilter</code> will populate the <code>HttpSession</code>
   * attribute named
   * <code>AbstractAuthenticationProcessingFilter.SPRING_SECURITY_SAVED_REQUEST_KEY</code>
   * with the requested target URL before calling this method.
   * <p>
   * Implementations should modify the headers on the <code>ServletResponse</code> as necessary to commence the authentication process.
   *
   * @param request       that resulted in an <code>AuthenticationException</code>
   * @param response      so that the user agent can begin authentication
   * @param authException that caused the invocation
   */
  @Override
  public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
      throws IOException {

    Map<String, Object> responseBody = new HashMap<>();
    responseBody.put("type", request.getRequestURI());
            responseBody.put("titre", "NOT_AUTHORIZED");
    responseBody.put("statut", HttpStatus.UNAUTHORIZED.value());
    if (authException instanceof TokenValidatorException) {
      responseBody.put("detail", "Token expiré. Vous n'êtes pas autorisé à accéder à cette ressource");
      responseBody.put("instance", request.getRequestURI() + "#TokenValidator");
    }
    else {
      responseBody.put("detail", "Missing Authorization header or no token provided");
      responseBody.put("instance", request.getRequestURI());
    }

    response.setStatus(HttpStatus.UNAUTHORIZED.value());
    response.setContentType("application/json");

    PrintWriter out = response.getWriter();
    ObjectMapper mapper = new ObjectMapper();
    mapper.writeValue(out, responseBody);
    out.flush();

  }
}

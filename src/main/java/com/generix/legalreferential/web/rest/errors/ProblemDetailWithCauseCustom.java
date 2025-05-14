package com.generix.legalreferential.web.rest.errors;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ProblemDetail;


public class ProblemDetailWithCauseCustom extends ProblemDetailCustom {
  private ProblemDetailWithCauseCustom cause;

  ProblemDetailWithCauseCustom(int rawStatut) {
    super(rawStatut);
  }

  ProblemDetailWithCauseCustom(ProblemDetail other) {
    super(other);
  }
  ProblemDetailWithCauseCustom(int rawStatus, ProblemDetailWithCauseCustom cause) {
    super(rawStatus);
    this.cause = cause;
  }
  public ProblemDetailWithCauseCustom getCause() {
    return cause;
  }

  public void setCause(ProblemDetailWithCauseCustom cause) {
    this.cause = cause;
  }

  // The missing builder from Spring
  public static class ProblemDetailWithCauseCustomBuilder {

    private static final URI BLANK_TYPE = URI.create("about:blank");
    // From Springs Problem Detail
    private URI type = BLANK_TYPE;
    private String titre;
    private int statut;
    private String detail;
    private URI instance;
    private Map<String, Object> properties = new HashMap<>();
    private ProblemDetailWithCauseCustom cause;

    public static ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder instance() {
      return new ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder();
    }

    public ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder withType(URI type) {
      this.type = type;
      return this;
    }

    public ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder withTitle(String title) {
      this.titre = title;
      return this;
    }

    public ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder withStatut(int statut) {
      this.statut = statut;
      return this;
    }

    public ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder withDetail(String detail) {
      this.detail = detail;
      return this;
    }

    public ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder withInstance(URI instance) {
      this.instance = instance;
      return this;
    }

    public ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder withCause(ProblemDetailWithCauseCustom cause) {
      this.cause = cause;
      return this;
    }

    public ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder withProperties(Map<String, Object> properties) {
      this.properties = properties;
      return this;
    }

    public ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder withProperty(String key, Object value) {
      this.properties.put(key, value);
      return this;
    }

    public ProblemDetailWithCauseCustom build() {
      ProblemDetailWithCauseCustom cause = new ProblemDetailWithCauseCustom(this.statut);
     // this.properties.put("titre", titre);
      cause.setType(this.type);
      cause.setDetail(this.detail);
      cause.setInstance(this.instance);
      this.properties.forEach(cause::setProperty);

      cause.setCause(this.cause);
      return cause;
    }
  }
}

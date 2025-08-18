package com.generix.legalreferential.web.rest.errors;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.net.URI;
import java.util.*;
import org.springframework.http.*;
import org.springframework.lang.Nullable;
import org.springframework.util.*;

@JsonInclude(Include.NON_DEFAULT)
@JsonPropertyOrder({ "type", "titre", "status", "detail", "instance" })
public class ProblemDetailCustom extends ProblemDetail {

    private static final URI BLANK_TYPE = URI.create("about:blank");

    private URI type = BLANK_TYPE;

    @Nullable
    private String titre;

    private int statut;

    @Nullable
    private String detail;

    @Nullable
    private URI instance;

    @JsonIgnore
    @Nullable
    private Map<String, Object> properties;

    /**
     * Protected constructor for subclasses.
     * <p>To create a {@link ProblemDetail} instance, use static factory methods,
     * {@link #forStatus(HttpStatusCode)} or {@link #forStatus(int)}.
     * @param rawStatusCode the response status to use
     */
    protected ProblemDetailCustom(int rawStatusCode) {
        this.statut = rawStatusCode;
    }

    /**
     * Copy constructor that a subclass can use to re-create and extend a
     * {@code ProblemDetail} with additional properties.
     */
    protected ProblemDetailCustom(ProblemDetailCustom other) {
        this.type = other.type;
        this.titre = other.titre;
        this.statut = other.statut;
        this.detail = other.detail;
        this.instance = other.instance;
        this.properties = (other.properties != null ? new LinkedHashMap<>(other.properties) : null);
    }

    protected ProblemDetailCustom(ProblemDetail other) {
        this.type = other.getType();
        this.titre = other.getTitle();
        this.statut = other.getStatus();
        this.detail = other.getDetail();
        this.instance = other.getInstance();
        this.properties = (other.getProperties() != null ? new LinkedHashMap<>(other.getProperties()) : null);
    }

    /**
     * No-arg constructor, for deserialization.
     */
    protected ProblemDetailCustom() {}

    /**
     * Setter for the {@link #getType() problem type}.
     * <p>By default, this is {@link #BLANK_TYPE}.
     * @param type the problem type
     */
    public void setType(URI type) {
        Assert.notNull(type, "'type' is required");
        this.type = type;
    }

    /**
     * Return the configured {@link #setType(URI) problem type}.
     */
    public URI getType() {
        return this.type;
    }

    public void setTitre(@Nullable String titre) {
        this.titre = titre;
    }

    @Nullable
    public String getTitre() {
        if (this.titre == null) {
            HttpStatus httpStatus = HttpStatus.resolve(this.statut);
            if (httpStatus != null) {
                return httpStatus.getReasonPhrase();
            }
        }
        return this.titre;
    }

    /**
     * Setter for the {@link #getStatus() problem status}.
     * @param httpStatus the problem status
     */
    public void setStatut(HttpStatus httpStatus) {
        this.statut = httpStatus.value();
    }

    /**
     * Setter for the {@link #getStatus() problem status}.
     * @param status the problem status
     */
    public void setStatut(int status) {
        this.statut = status;
    }

    /**
     * Return the status associated with the problem, provided either to the
     * constructor or configured via {@link #setStatut(int)}.
     */
    public int getStatut() {
        return this.statut;
    }

    /**
     * Setter for the {@link #getDetail() problem detail}.
     * <p>By default, this is not set.
     * @param detail the problem detail
     */
    public void setDetail(@Nullable String detail) {
        this.detail = detail;
    }

    /**
     * Return the configured {@link #setDetail(String) problem detail}.
     */
    @Nullable
    public String getDetail() {
        return this.detail;
    }

    /**
     * Setter for the {@link #getInstance() problem instance}.
     * <p>By default, when {@code ProblemDetail} is returned from an
     * {@code @ExceptionHandler} method, this is initialized to the request path.
     * @param instance the problem instance
     */
    public void setInstance(@Nullable URI instance) {
        this.instance = instance;
    }

    /**
     * Return the configured {@link #setInstance(URI) problem instance}.
     */
    @Nullable
    public URI getInstance() {
        return this.instance;
    }

    /**
     * Set a "dynamic" property to be added to a generic {@link #getProperties()
     * properties map}.
     * <p>When Jackson JSON is present on the classpath, any properties set here
     * are rendered as top level key-value pairs in the output JSON. Otherwise,
     * they are rendered as a {@code "properties"} sub-map.
     * @param name the property name
     * @param value the property value, possibly {@code null} if the intent is
     * to include a property with its value set to "null"
     * @see org.springframework.http.converter.json.ProblemDetailJacksonMixin
     */
    public void setProperty(String name, @Nullable Object value) {
        this.properties = (this.properties != null ? this.properties : new LinkedHashMap<>());
        this.properties.put(name, value);
    }

    /**
     * Setter for the {@link #getProperties() properties map}.
     * <p>By default, this is not set.
     * <p>When Jackson JSON is present on the classpath, any properties set here
     * are rendered as top level key-value pairs in the output JSON. Otherwise,
     * they are rendered as a {@code "properties"} sub-map.
     * @param properties the properties map
     * @since 6.0.14
     */
    public void setProperties(@Nullable Map<String, Object> properties) {
        this.properties = properties;
    }

    /**
     * Return a generic map of properties that are not known ahead of time,
     * possibly {@code null} if no properties have been added. To add a property,
     * use {@link #setProperty(String, Object)}.
     * <p>When Jackson JSON is present on the classpath, the content of this map
     * is unwrapped and rendered as top level key-value pairs in the output JSON.
     * Otherwise, they are rendered as a {@code "properties"} sub-map.
     * @see org.springframework.http.converter.json.ProblemDetailJacksonMixin
     */
    @Nullable
    public Map<String, Object> getProperties() {
        return this.properties;
    }

    @Override
    public boolean equals(@Nullable Object other) {
        return (
            this == other ||
            (other instanceof ProblemDetailCustom that &&
                getType().equals(that.getType()) &&
                ObjectUtils.nullSafeEquals(getTitre(), that.getTitre()) &&
                this.statut == that.statut &&
                ObjectUtils.nullSafeEquals(this.detail, that.detail) &&
                ObjectUtils.nullSafeEquals(this.instance, that.instance) &&
                ObjectUtils.nullSafeEquals(this.properties, that.properties))
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, getTitre(), this.statut, this.detail, this.instance, this.properties);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + initToStringContent() + "]";
    }

    /**
     * Return a String representation of the {@code ProblemDetail} fields.
     * Subclasses can override this to append additional fields.
     */
    protected String initToStringContent() {
        return (
            "type='" +
            getType() +
            "'" +
            ", titre='" +
            getTitre() +
            "'" +
            ", status=" +
            getStatus() +
            ", detail='" +
            getDetail() +
            "'" +
            ", instance='" +
            getInstance() +
            "'" +
            ", properties='" +
            getProperties() +
            "'"
        );
    }

    // Static factory methods

    /**
     * Create a {@code ProblemDetail} instance with the given status code.
     */
    public static ProblemDetailCustom forStatus(HttpStatusCode status) {
        Assert.notNull(status, "HttpStatusCode is required");
        return forStatus(status.value());
    }

    /**
     * Create a {@code ProblemDetail} instance with the given status value.
     */
    public static ProblemDetailCustom forStatus(int status) {
        return new ProblemDetailCustom(status);
    }

    /**
     * Create a {@code ProblemDetail} instance with the given status and detail.
     */
    public static ProblemDetailCustom forStatusAndDetail(HttpStatusCode status, @Nullable String detail) {
        Assert.notNull(status, "HttpStatusCode is required");
        ProblemDetailCustom problemDetailCustom = forStatus(status.value());
        problemDetailCustom.setDetail(detail);
        return problemDetailCustom;
    }
}

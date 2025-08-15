package com.generix.legalreferential.service.common;

import static com.generix.legalreferential.shared.Constants.DEFAULT_IGNORER;
import static com.generix.legalreferential.shared.Constants.DEFAULT_LIMITE;
import static com.generix.legalreferential.shared.Constants.DEFAULT_TRI_CHAMP;
import static com.generix.legalreferential.shared.Constants.DEFAULT_TRI_ORDER;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.domain.validation.SirenNumberConstraint;
import com.generix.legalreferential.service.error.AnnuaireException;
import jakarta.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import java.lang.reflect.*;
import java.net.URI;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.*;
import org.zalando.problem.Status;

/**
 * A utility class that provides common utility methods.
 * @since 1.0
 */
public final class UtilsService {

    /**
     * Retrieves the URI of the current HTTP request.
     * <p>
     * This method uses the {@link RequestContextHolder} to access the current {@link ServletRequestAttributes},
     * and from there, it extracts the {@link HttpServletRequest} to obtain the request URI.
     * If the {@link ServletRequestAttributes} is null, indicating that there is no active HTTP request,
     * it returns null.
     * </p>
     *
     * @return the URI of the current HTTP request, or null if no active request is found
     */
    public static URI getCurrentRequestUri() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            return URI.create(request.getRequestURI());
        }
        return null;
    }

    /**
     * Constructs a string representation of a field path from a given {@link InvalidFormatException}.
     * <p>
     * This method processes the path elements of the exception, building a path that includes field names and array indexes.
     * The result will be a dot-separated string representation, with array indexes enclosed in square brackets.
     * </p>
     *
     * @param ex the {@link InvalidFormatException} containing the path information
     * @return the constructed field path as a {@link String}
     */
    public static String getFieldPath(InvalidFormatException ex) {
        StringBuilder fieldPath = new StringBuilder();
        List<JsonMappingException.Reference> paths = ex.getPath();
        for (int i = 0; i < paths.size(); i++) {
            if (paths.get(i).getFieldName() != null) {
                fieldPath.append(paths.get(i).getFieldName());
            }
            if (paths.get(i).getFieldName() == null && paths.get(i).getIndex() != -1) {
                fieldPath.append("[" + paths.get(i).getIndex() + "]");
            }
            if (i + 1 < paths.size() && paths.get(i + 1).getFieldName() != null) {
                fieldPath.append(".");
            }
        }

        return fieldPath.toString();
    }

    /**
     * Génère un identifiant d'adressage pour une ligne d'adresse en combinant le SIREN, un suffixe optionnel,
     * un SIRET optionnel et un identifiant de routage optionnel.
     *
     * <p>L'identifiant d'adressage est construit en concaténant les valeurs non nulles et non vides,
     * séparées par un underscore (_).</p>
     *
     * @param siren Le SIREN de l'entité (obligatoire, non null et non vide).
     * @param suffix Un suffixe optionnel à ajouter à l'identifiant d'adressage (peut être null ou vide).
     * @param siret Le SIRET optionnel à inclure (peut être null ou vide).
     * @param identifiantRoutage Un identifiant de routage optionnel (peut être null ou vide).
     * @return Une chaîne de caractères représentant l'identifiant d'adressage construit.
     * @throws IllegalArgumentException Si le SIREN est null ou vide après suppression des espaces.
     */
    public static String getIdentifiantAdressageForAddressLine(
        @Nonnull @SirenNumberConstraint String siren,
        @Nullable String suffix,
        @Nullable String siret,
        @Nullable String identifiantRoutage
    ) {
        StringBuilder identifiantAdressage = new StringBuilder();

        if (siren.trim().isEmpty()) {
            throw new IllegalArgumentException("Le SIREN ne peut pas être null.");
        }
        identifiantAdressage.append(siren);
        if (suffix != null && !suffix.trim().isEmpty()) {
            identifiantAdressage.append("_").append(suffix);
        }
        if (siret != null && !siret.trim().isEmpty()) {
            identifiantAdressage.append("_").append(siret);
        }
        if (identifiantRoutage != null && !identifiantRoutage.trim().isEmpty()) {
            identifiantAdressage.append("_").append(identifiantRoutage);
        }

        return identifiantAdressage.toString();
    }

    /**
     * Retrieves a list of roles assigned to the currently authenticated user.
     * This method extracts the user's roles from the SecurityContext by accessing the
     * authentication object, then maps the authorities to a list of strings representing the roles.
     *
     * @return a List of strings, where each string is a role assigned to the authenticated user
     */
    public static List<String> getUserRoles() {
        return SecurityContextHolder.getContext()
            .getAuthentication()
            .getAuthorities()
            .stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.toList());
    }

    public static <T> T validateAndReturn(T searchRequest) throws Exception {
        Class<?> clazz = searchRequest.getClass();
        T newRequest = (T) clazz.getDeclaredConstructor().newInstance();

        // 0. Vérifier request
        if (isObjectEmpty(searchRequest)) {
            throw new AnnuaireException("La requête de recherche ne peut pas être nulle", "REQUEST_CANNOT_BE_NULL", Status.BAD_REQUEST);
        }

        // Copy all fields
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(searchRequest);

            switch (field.getName()) {
                case "filtres":
                    if (isObjectEmpty(value)) {
                        throw new AnnuaireException("Vous devez renseigner au moins un filtre", "SEARCH_FILTERS_NULL", Status.BAD_REQUEST);
                    }
                    field.set(newRequest, value);
                    break;
                case "limite":
                    field.set(newRequest, value != null ? value : DEFAULT_LIMITE);
                    break;
                case "ignorer":
                    field.set(newRequest, value != null ? value : DEFAULT_IGNORER);
                    break;
                case "tris":
                    List<?> trisList = (List<?>) value;
                    if (CollectionUtils.isEmpty(trisList)) {
                        ParameterizedType listType = (ParameterizedType) field.getGenericType();
                        Class<?> triClass = (Class<?>) listType.getActualTypeArguments()[0];
                        Object defaultTri = triClass.getDeclaredConstructor().newInstance();

                        Field champField = triClass.getDeclaredField("champ");
                        champField.setAccessible(true);
                        Class<?> enumType = champField.getType();
                        Object enumValue = Enum.valueOf((Class<Enum>) enumType, DEFAULT_TRI_CHAMP);
                        champField.set(defaultTri, enumValue);

                        Field ordreField = triClass.getDeclaredField("ordre");
                        ordreField.setAccessible(true);
                        Class<?> ordreEnumType = ordreField.getType();
                        Object ordreEnumValue = Enum.valueOf((Class<Enum>) ordreEnumType, DEFAULT_TRI_ORDER);
                        ordreField.set(defaultTri, ordreEnumValue);

                        List<Object> newTris = new ArrayList<>();
                        newTris.add(defaultTri);
                        field.set(newRequest, newTris);
                    } else {
                        field.set(newRequest, trisList);
                    }
                    break;
                case "champs":
                    List<?> champsList = (List<?>) value;
                    if (CollectionUtils.isEmpty(champsList)) {
                        ParameterizedType listType = (ParameterizedType) field.getGenericType();
                        Class<?> champClass = (Class<?>) listType.getActualTypeArguments()[0];
                        Object[] enumConstants = champClass.getEnumConstants();
                        if (enumConstants != null) {
                            field.set(newRequest, Arrays.asList(enumConstants));
                        } else {
                            field.set(newRequest, new ArrayList<>());
                        }
                    } else {
                        field.set(newRequest, champsList);
                    }
                    break;
                default:
                    field.set(newRequest, value);
                    break;
            }
        }

        return newRequest;
    }

    public static boolean isObjectEmpty(Object obj) throws IllegalAccessException {
        if (obj == null) return true;

        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(obj);
            if (value != null) {
                if (value instanceof String && !((String) value).isBlank()) return false;
                if (!(value instanceof String)) return false;
            }
        }
        return true;
    }
}

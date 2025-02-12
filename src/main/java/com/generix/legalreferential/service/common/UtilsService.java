package com.generix.legalreferential.service.common;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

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
}

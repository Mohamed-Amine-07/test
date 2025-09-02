package com.generix.legalreferential.config;

import com.generix.legalreferential.web.rest.annuairepublic.v2.impl.CodeRoutageApiController;
import com.generix.legalreferential.web.rest.annuairepublic.v2.impl.ExtentionFlux13ApiController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.method.HandlerMethod;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class Flux13InterceptorTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HandlerMethod mockHandlerMethod;

    @InjectMocks
    private Flux13Interceptor interceptor;

    private MockedStatic<Flux13ContextHolder> mockedContextHolder;

    @BeforeEach
    void setUp() {
        // Mock the static methods of Flux13ContextHolder for each test
        mockedContextHolder = mockStatic(Flux13ContextHolder.class);
    }

    @AfterEach
    void tearDown() {
        // It's crucial to close the static mock after each test to avoid state leakage
        mockedContextHolder.close();
    }

    @Test
    @DisplayName("preHandle should set context when handler matches target controller and method")
    void preHandle_whenHandlerIsMatching_shouldSetContext() throws Exception {
        // Arrange
        Method targetMethod = null;
        for (Method method : ExtentionFlux13ApiController.class.getDeclaredMethods()) {
            if (method.getName().equals("lignesAnnuaireEtCodesRoutagePost")) {
                targetMethod = method;
                break;
            }
        }

        assertNotNull(targetMethod, "Target method should not be null for this test.");
        when(mockHandlerMethod.getBeanType()).thenReturn((Class) ExtentionFlux13ApiController.class);
        when(mockHandlerMethod.getMethod()).thenReturn(targetMethod);

        // Act
        boolean result = interceptor.preHandle(request, response, mockHandlerMethod);

        // Assert
        assertTrue(result, "preHandle should always return true");
        mockedContextHolder.verify(() -> Flux13ContextHolder.setFlux13(true), times(1));
    }

    @Test
    @DisplayName("preHandle should not set context for a different controller")
    void preHandle_whenControllerDoesNotMatch_shouldNotSetContext() throws Exception {
        // Arrange

        Class<CodeRoutageApiController> otherControllerClass = CodeRoutageApiController.class;
        Method targetMethod = null;
        for (Method method : otherControllerClass.getDeclaredMethods()) {
            if (method.getName().equals("codeRoutageIdInstanceidInstanceGet")) {
                targetMethod = method;
                break;
            }
        }

        assertNotNull(targetMethod, "Target method should not be null for this test.");
        when(mockHandlerMethod.getBeanType()).thenReturn((Class) otherControllerClass);
        when(mockHandlerMethod.getMethod()).thenReturn(targetMethod);

        // Act
        boolean result = interceptor.preHandle(request, response, mockHandlerMethod);

        // Assert
        assertTrue(result, "preHandle should always return true");
        mockedContextHolder.verify(() -> Flux13ContextHolder.setFlux13(anyBoolean()), never());
    }

    @Test
    @DisplayName("preHandle should not set context for a different method in the same controller")
    void preHandle_whenMethodDoesNotMatch_shouldNotSetContext() throws Exception {
        // Arrange
        Class<ExtentionFlux13ApiController> controllerClass = ExtentionFlux13ApiController.class;
        Method targetMethod = null;
        for (Method method : controllerClass.getDeclaredMethods()) {
            if (method.getName().equals("lignesAnnuaireEtCodesRoutageGet")) {
                targetMethod = method;
                break;
            }
        }

        assertNotNull(targetMethod, "Target method should not be null for this test.");
        when(mockHandlerMethod.getBeanType()).thenReturn((Class) ExtentionFlux13ApiController.class);
        when(mockHandlerMethod.getMethod()).thenReturn(targetMethod);

        // Act
        boolean result = interceptor.preHandle(request, response, mockHandlerMethod);

        // Assert
        assertTrue(result, "preHandle should always return true");
        mockedContextHolder.verify(() -> Flux13ContextHolder.setFlux13(anyBoolean()), never());
    }

    @Test
    @DisplayName("preHandle should not set context when handler is not a HandlerMethod")
    void preHandle_whenHandlerIsNotHandlerMethod_shouldNotSetContext() {
        // Arrange
        Object nonHandlerMethodObject = new Object();

        // Act
        boolean result = interceptor.preHandle(request, response, nonHandlerMethodObject);

        // Assert
        assertTrue(result, "preHandle should always return true");
        mockedContextHolder.verify(() -> Flux13ContextHolder.setFlux13(anyBoolean()), never());
    }

    @Test
    @DisplayName("afterCompletion should always clear the context")
    void afterCompletion_shouldClearContext() {
        // Arrange
        Object handler = new Object();
        Exception ex = new Exception();

        // Act
        interceptor.afterCompletion(request, response, handler, ex);

        // Assert
        mockedContextHolder.verify(Flux13ContextHolder::clear, times(1));
    }
}

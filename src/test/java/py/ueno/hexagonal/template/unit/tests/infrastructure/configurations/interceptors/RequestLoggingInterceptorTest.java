package py.ueno.hexagonal.template.unit.tests.infrastructure.configurations.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.slf4j.MDC;
import py.ueno.hexagonal.template.interfaces.rest.configurations.MDCKeys;
import py.ueno.hexagonal.template.interfaces.rest.interceptors.RequestLoggingInterceptor;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class RequestLoggingInterceptorTest {

    private RequestLoggingInterceptor requestLoggingInterceptor;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private Object handler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        requestLoggingInterceptor = new RequestLoggingInterceptor();
    }

    @Test
    void testPreHandle() {
        when(request.getMethod()).thenReturn("GET");
        when(request.getRequestURI()).thenReturn("/test-uri");
        when(request.getQueryString()).thenReturn("param1=value1");

        boolean result = requestLoggingInterceptor.preHandle(request, response, handler);

        assertTrue(result);
        verify(request, times(1)).getRequestURI();
        verify(request, times(3)).getQueryString();
        assertTrue(MDC.get(MDCKeys.HTTP_METHOD.getValue()).equals("GET"));
        assertTrue(MDC.get(MDCKeys.REQUEST_URI.getValue()).equals("/test-uri?param1=value1"));
        assertTrue(MDC.get(MDCKeys.QUERY_PARAMS.getValue()).equals("param1=value1"));
    }

    @Test
    void testPostHandle() {
        requestLoggingInterceptor.postHandle(request, response, handler, null);
        // No assertions needed as we are just logging
    }
}
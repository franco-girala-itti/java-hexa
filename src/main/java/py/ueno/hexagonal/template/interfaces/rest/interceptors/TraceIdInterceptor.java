package py.ueno.hexagonal.template.interfaces.rest.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import py.ueno.hexagonal.template.interfaces.rest.configurations.MDCKeys;

import java.util.UUID;

import static py.ueno.hexagonal.template.interfaces.rest.configurations.InterceptorsConfiguration.TRACE_ID_HEADER;

@Component
public class TraceIdInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String traceId = request.getHeader(TRACE_ID_HEADER);
        if (traceId == null) {
            traceId = UUID.randomUUID().toString();
        }
        MDC.put(MDCKeys.TRACE_ID.getValue(), traceId);
        return true;
    }
}
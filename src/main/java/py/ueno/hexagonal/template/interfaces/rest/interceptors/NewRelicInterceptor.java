package py.ueno.hexagonal.template.interfaces.rest.interceptors;

import com.newrelic.api.agent.NewRelic;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import py.ueno.hexagonal.template.interfaces.rest.configurations.MDCKeys;

@Component
public class NewRelicInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        NewRelic.addCustomParameter("requestQueryParams", request.getQueryString());
        NewRelic.addCustomParameter("requestTraceId", MDC.get(MDCKeys.TRACE_ID.getValue()));

        return true;
    }
}
package py.ueno.hexagonal.template.interfaces.rest.configurations;

import feign.RequestInterceptor;
import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Optional;

import static py.ueno.hexagonal.template.interfaces.rest.configurations.InterceptorsConfiguration.TRACE_ID_HEADER;


@Configuration
public class ClientConfiguration {
    @Bean
    public RequestInterceptor requestInterceptor() {
        // LOGGER NOTE: This would append the traceID to the request header in the feign client
        return requestTemplate -> {
            Optional.ofNullable(MDC.get(MDCKeys.TRACE_ID.getValue()))
                    .ifPresent(traceId -> requestTemplate.header(TRACE_ID_HEADER, traceId));
        };
    }
}
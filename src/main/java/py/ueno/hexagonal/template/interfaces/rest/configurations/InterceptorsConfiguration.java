package py.ueno.hexagonal.template.interfaces.rest.configurations;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import py.ueno.hexagonal.template.interfaces.rest.interceptors.MdcCleanupInterceptor;
import py.ueno.hexagonal.template.interfaces.rest.interceptors.NewRelicInterceptor;
import py.ueno.hexagonal.template.interfaces.rest.interceptors.RequestLoggingInterceptor;
import py.ueno.hexagonal.template.interfaces.rest.interceptors.TraceIdInterceptor;

@Configuration
public class InterceptorsConfiguration implements WebMvcConfigurer {
    public static String TRACE_ID_HEADER;
    @Value("${traceIdHeader}")
    private String traceIdHeader;
    @PostConstruct
    public void init() {
        TRACE_ID_HEADER = traceIdHeader;
    }
    public static String getTraceIdHeader() {
        return TRACE_ID_HEADER;
    }

    private final RequestLoggingInterceptor requestLoggingInterceptor;
    private final TraceIdInterceptor traceIdInterceptor;
    private final MdcCleanupInterceptor mdcCleanupInterceptor;
    private final NewRelicInterceptor newRelicInterceptor;

    @Autowired
    public InterceptorsConfiguration(
            RequestLoggingInterceptor requestLoggingInterceptor,
            TraceIdInterceptor traceIdInterceptor,
            MdcCleanupInterceptor mdcCleanupInterceptor,
            NewRelicInterceptor newRelicInterceptor
    ) {
            this.requestLoggingInterceptor = requestLoggingInterceptor;
            this.traceIdInterceptor = traceIdInterceptor;
            this.mdcCleanupInterceptor = mdcCleanupInterceptor;
            this.newRelicInterceptor = newRelicInterceptor;
        }

        @Override
        public void addInterceptors(InterceptorRegistry registry) {
            registry.addInterceptor(traceIdInterceptor).order(1);
            registry.addInterceptor(requestLoggingInterceptor).order(2);
            registry.addInterceptor(newRelicInterceptor).order(3);
            registry.addInterceptor(mdcCleanupInterceptor).order(99);
        }
    }
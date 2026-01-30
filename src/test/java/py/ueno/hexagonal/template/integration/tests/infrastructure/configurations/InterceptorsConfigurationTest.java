package py.ueno.hexagonal.template.integration.tests.infrastructure.configurations;

import org.junit.jupiter.api.Test;
import py.ueno.hexagonal.template.interfaces.rest.configurations.InterceptorsConfiguration;
import py.ueno.hexagonal.template.integration.tests.ExampleBaseIT;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InterceptorsConfigurationTest extends ExampleBaseIT {
    @Test
    public void testGetTraceIdHeader() {
        String traceIdHeader = InterceptorsConfiguration.getTraceIdHeader();

        assertEquals("X-Trace-Id", traceIdHeader);
    }
}

package py.ueno.hexagonal.template.unit.tests.infrastructure.adapters.outbound;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;
import py.ueno.hexagonal.template.infrastructure.outbound.ExampleWebServiceAdapter;
import py.ueno.hexagonal.template.infrastructure.outbound.mappers.ExampleCodeResponseToExampleCode;
import py.ueno.hexagonal.template.infrastructure.outbound.data.ws.ExampleCodeClient;
import py.ueno.hexagonal.template.infrastructure.outbound.data.ws.dtos.ExampleCodeResponseDto;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class ExampleWebServiceAdapterTest {
    ExampleWebServiceAdapter exampleWebServiceAdapter;
    ExampleCodeClient exampleCodeClient = Mockito.mock(ExampleCodeClient.class);
    ExampleCodeResponseToExampleCode exampleCodeResponseToExampleCode = Mockito.mock(ExampleCodeResponseToExampleCode.class);

    @BeforeEach
    public void setUp() {
        exampleWebServiceAdapter = new ExampleWebServiceAdapter(exampleCodeClient, exampleCodeResponseToExampleCode);

        Mockito.when(exampleCodeClient.get(any())).thenReturn(new ExampleCodeResponseDto("example"));
        Mockito.when(exampleCodeResponseToExampleCode.apply(any())).thenReturn(new ExampleCode("example"));
    }

    @Test
    public void get_callsTheExampleCodeClient() {
        exampleWebServiceAdapter.get(new Example("example"));

        verify(exampleCodeClient, times(1)).get(any());
    }

    @Test
    public void get_callsTheExampleCodeResponseToExampleCode() {
        exampleWebServiceAdapter.get(new Example("example"));

        verify(exampleCodeResponseToExampleCode, times(1)).apply(any());
    }
}

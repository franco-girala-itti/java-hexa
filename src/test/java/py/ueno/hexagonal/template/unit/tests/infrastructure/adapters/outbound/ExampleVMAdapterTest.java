package py.ueno.hexagonal.template.unit.tests.infrastructure.adapters.outbound;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;
import py.ueno.hexagonal.template.infrastructure.outbound.ExampleVMAdapter;
import py.ueno.hexagonal.template.infrastructure.outbound.mappers.ExampleCodeResponseToExampleCode;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class ExampleVMAdapterTest {
    ExampleVMAdapter exampleVMAdapter;
    ExampleCodeResponseToExampleCode exampleCodeResponseToExampleCode = Mockito.mock(ExampleCodeResponseToExampleCode.class);

    @BeforeEach
    public void setUp() {
        exampleVMAdapter = new ExampleVMAdapter(exampleCodeResponseToExampleCode);

        Mockito.when(exampleCodeResponseToExampleCode.apply(any())).thenReturn(new ExampleCode("example"));
    }

    @Test
    public void get_callsTheExampleCodeResponseToExampleCode() {
        exampleVMAdapter.get(new Example("example"));

        verify(exampleCodeResponseToExampleCode, times(1)).apply(any());
    }
}

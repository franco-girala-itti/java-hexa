package py.ueno.hexagonal.template.unit.tests.infrastructure.interfaces.rest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleResponseDTO;
import py.ueno.hexagonal.template.infrastructure.inbound.CreateExamplePort;
import py.ueno.hexagonal.template.interfaces.rest.ExampleController;
import py.ueno.hexagonal.template.interfaces.rest.adapters.CreateExampleRestAdapter;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class ExampleControllerTest {
    ExampleController exampleController;
    ExampleRequestDTO exampleRequestDTO = new ExampleRequestDTO().toBeUpdatedExampleField("example");
    CreateExampleRestAdapter createExamplePort = Mockito.mock(CreateExampleRestAdapter.class);
    ExampleResponseDTO exampleResponseDTO = new ExampleResponseDTO().updatedExampleField("example");

    @BeforeEach
    public void setUp() {
        exampleController = new ExampleController(createExamplePort);

        Mockito.when(createExamplePort.apply(exampleRequestDTO)).thenReturn(exampleResponseDTO);
    }

    @Test
    public void createExample_callsTheExampleHandler() {
        exampleController.createExample(exampleRequestDTO);

        verify(createExamplePort, times(1)).apply(exampleRequestDTO);
    }
}

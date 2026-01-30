package py.ueno.hexagonal.template.unit.tests.business.usecases;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import py.ueno.hexagonal.template.application.ports.ExamplePort;
import py.ueno.hexagonal.template.application.usecases.CreateExampleUseCaseImpl;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class CreateExampleUseCaseTest {
    CreateExampleUseCaseImpl createExampleUseCase;
    String externalId = "abc321";
    ExampleCode exampleCode = new ExampleCode(externalId);
    ExamplePort examplePort = Mockito.mock(ExamplePort.class);
    Example example = Mockito.mock(Example.class);

    @BeforeEach
    public void setUp() {
        Mockito.when(examplePort.get(any())).thenReturn(exampleCode);
        Mockito.when(example.doExampleStuff(any())).thenReturn(new Example(externalId));

        createExampleUseCase = new CreateExampleUseCaseImpl(examplePort);
    }

    @Test
    public void execute_callsTheExamplePort() {
        createExampleUseCase.execute(example);

        verify(examplePort, times(1)).get(any());
    }

    @Test
    public void execute_callsDoExampleStuff() {
        createExampleUseCase.execute(example);

        verify(example, times(1)).doExampleStuff(any());
    }
}

package py.ueno.hexagonal.template.unit.tests.infrastructure.adapters.inbound.handlers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.slf4j.Logger;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.usecases.CreateExampleUseCase;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleResponseDTO;
import py.ueno.hexagonal.template.infrastructure.inbound.CreateExamplePort;
import py.ueno.hexagonal.template.logger.MaskedExampleRequestDTO;
import py.ueno.hexagonal.template.interfaces.rest.mappers.ExampleRequestToExampleMapper;
import py.ueno.hexagonal.template.infrastructure.outbound.mappers.ExampleToExampleResponse;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class CreateExamplePortTest {
    @Mock
    private Logger logger;

    CreateExamplePort createExamplePort;

    Example example = new Example("code");
    CreateExampleUseCase createExampleUseCase = Mockito.mock(CreateExampleUseCase.class);
    ExampleRequestToExampleMapper mapperToDomain = Mockito.mock(ExampleRequestToExampleMapper.class);
    ExampleToExampleResponse mapperToResponse = Mockito.mock(ExampleToExampleResponse.class);
    MaskedExampleRequestDTO dtoToString = Mockito.mock(MaskedExampleRequestDTO.class);

    @BeforeEach
    public void setUp() {
        Mockito.when(mapperToDomain.apply(any())).thenReturn(example);
        Mockito.when(mapperToResponse.apply(any())).thenReturn(new ExampleResponseDTO());
        Mockito.when(createExampleUseCase.execute(any())).thenReturn(example);
        Mockito.when(dtoToString.toString(any())).thenReturn(any());

        createExamplePort = new RestHandlerConfiguration().createRESTExampleHandler(createExampleUseCase, mapperToDomain, mapperToResponse, dtoToString);
    }

    @Test
    public void apply_callsTheMapperToDomain() {
        createExamplePort.apply(new ExampleRequestDTO());

        verify(mapperToDomain, times(1)).apply(any());
    }

    @Test
    public void apply_callsTheUseCase() {
        createExamplePort.apply(new ExampleRequestDTO());

        verify(createExampleUseCase, times(1)).execute(any());
    }

    @Test
    public void apply_callsTheMapperToResponse() {
        createExamplePort.apply(new ExampleRequestDTO());

        verify(mapperToResponse, times(1)).apply(any());
    }

    @Test
    public void apply_callsTheDtoToString() {
        createExamplePort.apply(new ExampleRequestDTO());

        verify(dtoToString, times(1)).toString(any());
    }

    @Test
    void apply_shouldThrowException_whenInboundMapperThrowsException() {
        ExampleRequestDTO requestDTO = new ExampleRequestDTO();
        when(mapperToDomain.apply(requestDTO)).thenThrow(new RuntimeException("Test exception"));

        assertThrows(
                RuntimeException.class,
                () -> createExamplePort.apply(requestDTO)
        );
    }
}

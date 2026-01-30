package py.ueno.hexagonal.template.interfaces.rest.adapters;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import py.ueno.hexagonal.template.domain.annotations.InboundRestAdapter;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.usecases.CreateExampleUseCase;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleResponseDTO;
import py.ueno.hexagonal.template.infrastructure.inbound.CreateExamplePort;
import py.ueno.hexagonal.template.logger.MaskedDTO;

import java.util.function.Function;

@InboundRestAdapter
public class CreateExampleRestAdapter extends CreateExamplePort<ExampleRequestDTO, ResponseEntity<ExampleResponseDTO>> {

    public CreateExampleRestAdapter(CreateExampleUseCase useCase, Function<ExampleRequestDTO, Example> inboundMapper, Function<Example, ExampleResponseDTO> outboundMapper, MaskedDTO<ExampleRequestDTO> maskedDTO) {
        super(useCase, inboundMapper, (e) -> ResponseEntity.status(HttpStatus.CREATED).body(outboundMapper.apply(e)) , maskedDTO);
    }
}

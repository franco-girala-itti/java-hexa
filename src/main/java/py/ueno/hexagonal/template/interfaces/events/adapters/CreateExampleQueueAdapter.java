package py.ueno.hexagonal.template.interfaces.events.adapters;

import py.ueno.hexagonal.template.domain.annotations.InboundQueueAdapter;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.usecases.CreateExampleUseCase;
import py.ueno.hexagonal.template.infrastructure.inbound.CreateExamplePort;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;
import py.ueno.hexagonal.template.logger.MaskedDTO;

import java.util.function.Function;

@InboundQueueAdapter
public class CreateExampleQueueAdapter extends CreateExamplePort<ExampleSQSDTO, Void> {

    public CreateExampleQueueAdapter(CreateExampleUseCase useCase,
                                     Function<ExampleSQSDTO, Example> inboundMapper,
                                     MaskedDTO<ExampleSQSDTO> maskedDTO) {
        super(useCase, inboundMapper, example -> null, maskedDTO);
    }

}

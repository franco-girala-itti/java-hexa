package py.ueno.hexagonal.template.infrastructure.inbound;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.usecases.CreateExampleUseCase;
import py.ueno.hexagonal.template.logger.MaskedDTO;

import java.util.function.Function;

public class CreateExamplePort<T, R> implements Function<T, R> {
    private static final Logger logger = LoggerFactory.getLogger(CreateExamplePort.class);
    private final CreateExampleUseCase useCase;
    private final Function<T, Example> inboundMapper;
    private final Function<Example, R> outboundMapper;
    private final MaskedDTO<T> maskedDTO;

    public CreateExamplePort(
            CreateExampleUseCase useCase,
            Function<T, Example> inboundMapper,
            Function<Example, R> outboundMapper,
            MaskedDTO<T> maskedDTO) {
        this.useCase = useCase;
        this.inboundMapper = inboundMapper;
        this.outboundMapper = outboundMapper;
        this.maskedDTO = maskedDTO;
    }

    @Override
    public R apply(T t) {
        try {
            logger.debug("CreateExampleHandler::apply - DTO: {}", maskedDTO.toString(t));
            Example apply = inboundMapper.apply(t);
            return outboundMapper.apply(useCase.execute(apply));
        } catch (Exception e) {
            logger.error("Error when handling DTO: {}", maskedDTO.toString(t));
            throw e;
        }
    }
}

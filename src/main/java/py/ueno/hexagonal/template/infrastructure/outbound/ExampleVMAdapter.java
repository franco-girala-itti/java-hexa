package py.ueno.hexagonal.template.infrastructure.outbound;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import py.ueno.hexagonal.template.application.ports.ExamplePort;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;
import py.ueno.hexagonal.template.infrastructure.outbound.mappers.ExampleCodeResponseToExampleCode;
import py.ueno.hexagonal.template.infrastructure.outbound.data.ws.dtos.ExampleCodeResponseDto;

@Component
@ConditionalOnProperty(name = "example.adapters.configuration", havingValue = "vm")
public class ExampleVMAdapter implements ExamplePort {
    private static final Logger logger = LoggerFactory.getLogger(ExampleVMAdapter.class);
    private final ExampleCodeResponseToExampleCode mapper;

    public ExampleVMAdapter(ExampleCodeResponseToExampleCode mapper) {
        this.mapper = mapper;
    }

    @Override
    public ExampleCode get(Example example) {
        logger.debug("ExampleVMAdapter::get");
        // NOTE: Duplicates original
        return mapper.apply(new ExampleCodeResponseDto(example.code()));
    }
}

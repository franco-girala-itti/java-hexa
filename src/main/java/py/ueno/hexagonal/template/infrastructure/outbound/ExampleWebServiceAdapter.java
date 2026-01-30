package py.ueno.hexagonal.template.infrastructure.outbound;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import py.ueno.hexagonal.template.application.ports.ExamplePort;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;
import py.ueno.hexagonal.template.infrastructure.outbound.mappers.ExampleCodeResponseToExampleCode;
import py.ueno.hexagonal.template.infrastructure.outbound.data.ws.ExampleCodeClient;

@Component
@ConditionalOnProperty(name = "example.adapters.configuration", havingValue = "ws")
public class ExampleWebServiceAdapter implements ExamplePort {
    private static final Logger logger = LoggerFactory.getLogger(ExampleWebServiceAdapter.class);
    private final ExampleCodeClient client;
    private final ExampleCodeResponseToExampleCode mapper;

    public ExampleWebServiceAdapter(ExampleCodeClient client, ExampleCodeResponseToExampleCode mapper) {
        this.client = client;
        this.mapper = mapper;
    }

    @Override
    public ExampleCode get(Example example) {
        logger.debug("ExampleWebServiceAdapter::get");
        return mapper.apply(client.get(example.code()));
    }
}

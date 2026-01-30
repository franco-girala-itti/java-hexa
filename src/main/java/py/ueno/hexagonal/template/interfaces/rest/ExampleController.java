package py.ueno.hexagonal.template.interfaces.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleResponseDTO;
import py.ueno.hexagonal.template.infrastructure.inbound.CreateExamplePort;
import py.ueno.hexagonal.template.infrastructure.interfaces.rest.resources.ExamplesResource;
import py.ueno.hexagonal.template.interfaces.rest.adapters.CreateExampleRestAdapter;

@RestController
public class ExampleController implements ExamplesResource {
    private static final Logger logger = LoggerFactory.getLogger(ExampleController.class);

    private final CreateExamplePort<ExampleRequestDTO, ResponseEntity<ExampleResponseDTO>> exampleHandler;

    public ExampleController(CreateExampleRestAdapter exampleHandler) {
        this.exampleHandler = exampleHandler;
    }

    @Override
    public ResponseEntity<ExampleResponseDTO> createExample(ExampleRequestDTO exampleRequestDTO) {
        logger.debug("ExampleController::createExample");
        return exampleHandler.apply(exampleRequestDTO);
    }
}

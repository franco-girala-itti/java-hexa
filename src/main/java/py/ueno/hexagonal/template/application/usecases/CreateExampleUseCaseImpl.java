package py.ueno.hexagonal.template.application.usecases;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import py.ueno.hexagonal.template.application.ports.ExamplePort;
import py.ueno.hexagonal.template.domain.annotations.UseCase;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;
import py.ueno.hexagonal.template.domain.usecases.CreateExampleUseCase;

@UseCase
public class CreateExampleUseCaseImpl implements CreateExampleUseCase {
    private static final Logger logger = LoggerFactory.getLogger(CreateExampleUseCaseImpl.class);
    private final ExamplePort examplePort;

    public CreateExampleUseCaseImpl(ExamplePort examplePort) {
        this.examplePort = examplePort;
    }

    @Override
    public Example execute(Example example) {
        logger.debug("CreateExampleUseCaseImpl::execute");
        ExampleCode externalId = this.examplePort.get(example);
        return example.doExampleStuff(externalId);
    }
}

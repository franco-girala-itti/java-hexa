package py.ueno.hexagonal.template.interfaces.events.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;

import java.util.function.Function;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;

@Mapper(componentModel = "spring", injectionStrategy = CONSTRUCTOR)
public interface ExampleSQSMessageDtoToExampleMapper extends Function<ExampleSQSDTO, Example> {
    @Mapping(target = "code", source = "message.toBeUpdatedExampleField")
    Example apply(ExampleSQSDTO exampleSQSDTO);
}


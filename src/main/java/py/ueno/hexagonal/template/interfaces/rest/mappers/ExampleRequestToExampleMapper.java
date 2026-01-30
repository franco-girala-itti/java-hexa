package py.ueno.hexagonal.template.interfaces.rest.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;

import java.util.function.Function;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;

@Mapper(componentModel = "spring",  injectionStrategy = CONSTRUCTOR)
public interface ExampleRequestToExampleMapper extends Function<ExampleRequestDTO, Example> {
    @Mapping(target = "code", source = "toBeUpdatedExampleField")
    Example apply(ExampleRequestDTO example);
}

package py.ueno.hexagonal.template.infrastructure.outbound.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleResponseDTO;

import java.util.function.Function;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;

@Mapper(componentModel = "spring",  injectionStrategy = CONSTRUCTOR)
public interface ExampleToExampleResponse extends Function<Example, ExampleResponseDTO> {
    @Mapping(target = "updatedExampleField", source = "code")
    ExampleResponseDTO apply(Example example);
}

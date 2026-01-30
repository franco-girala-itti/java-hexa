package py.ueno.hexagonal.template.infrastructure.outbound.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;
import py.ueno.hexagonal.template.infrastructure.outbound.data.ws.dtos.ExampleCodeResponseDto;

import java.util.function.Function;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;


@Mapper(componentModel = "spring",  injectionStrategy = CONSTRUCTOR)
public interface ExampleCodeResponseToExampleCode extends Function<ExampleCodeResponseDto, ExampleCode> {
    @Mapping(target = "code", source = "code")
    ExampleCode apply(ExampleCodeResponseDto example);
}

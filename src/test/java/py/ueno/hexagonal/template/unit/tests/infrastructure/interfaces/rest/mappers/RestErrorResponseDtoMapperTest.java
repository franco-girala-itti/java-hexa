package py.ueno.hexagonal.template.unit.tests.infrastructure.interfaces.rest.mappers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import py.ueno.hexagonal.template.domain.errors.DomainError;
import py.ueno.hexagonal.template.domain.exceptions.DomainException;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ErrorResponseDTO;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ErrorResponseDetailsInnerDTO;
import py.ueno.hexagonal.template.interfaces.rest.mappers.RestErrorResponseDtoMapper;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RestErrorResponseDtoMapperTest {
    RestErrorResponseDtoMapper mapper;
    DomainException domainException;
    RuntimeException runtimeException;

    @BeforeEach
    public void setUp() {
        mapper = new RestErrorResponseDtoMapper();
        domainException = mock(DomainException.class);
        runtimeException = mock(RuntimeException.class);
    }

    @Test
    @DisplayName("Given a DomainException without errors to be mapped, when the mapper is called then returns no details")
    void testMapToErrorResponseDTO_noErrors() {
        when(domainException.errors()).thenReturn(Map.of());

        ErrorResponseDTO dto = mapper.mapToErrorResponseDTO("Error message", HttpStatus.UNPROCESSABLE_ENTITY, domainException);

        assertEquals("Error message", dto.getMessage());
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY.value(), dto.getStatus());
        assertEquals(0, dto.getDetails().size());
    }

    @Test
    @DisplayName("Given a DomainException with errors to be mapped, when the mapper is called then returns details")
    void testMapToErrorResponseDTO_multipleErrors() {
        DomainError domainError1 = new DomainError("code should match ^[a-z0-9]+$", 422102);
        DomainError domainError2 = new DomainError("name is required", 422103);
        when(domainException.errors()).thenReturn(Map.of("code", domainError1, "name", domainError2));

        ErrorResponseDTO dto = mapper.mapToErrorResponseDTO("Error message", HttpStatus.UNPROCESSABLE_ENTITY, domainException);

        assertEquals("Error message", dto.getMessage());
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY.value(), dto.getStatus());
        assertEquals(2, dto.getDetails().size());
        ErrorResponseDetailsInnerDTO detail1 = dto.getDetails().get(0);
        assertEquals("422102", detail1.getCode());
        assertEquals("code", detail1.getField());
        assertEquals("code should match ^[a-z0-9]+$", detail1.getMessage());
        ErrorResponseDetailsInnerDTO detail2 = dto.getDetails().get(1);
        assertEquals("422103", detail2.getCode());
        assertEquals("name", detail2.getField());
        assertEquals("name is required", detail2.getMessage());
    }

    @Test
    @DisplayName("Given a RuntimeException to be mapped, when the mapper is called then returns no details")
    void testMapToErrorResponseDTO_noDomainException() {
        when(domainException.errors()).thenReturn(Map.of());

        ErrorResponseDTO dto = mapper.mapToErrorResponseDTO("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR, runtimeException);

        assertEquals("Internal server error", dto.getMessage());
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), dto.getStatus());
        assertEquals(0, dto.getDetails().size());
    }
}
package py.ueno.hexagonal.template.interfaces.rest.mappers;

import org.slf4j.MDC;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import py.ueno.hexagonal.template.domain.errors.DomainError;
import py.ueno.hexagonal.template.domain.exceptions.DomainException;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ErrorResponseDTO;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ErrorResponseDetailsInnerDTO;
import py.ueno.hexagonal.template.interfaces.rest.configurations.MDCKeys;

import java.util.List;
import java.util.Map;

@Component
public class RestErrorResponseDtoMapper {
    public ErrorResponseDTO mapToErrorResponseDTO(String message, HttpStatusCode httpStatus, Exception e) {
        ErrorResponseDTO dto = new ErrorResponseDTO();
        dto.setMessage(message);
        dto.setStatus(httpStatus.value());
        dto.setTraceId(MDC.get(MDCKeys.TRACE_ID.getValue()));
        dto.setDetails(mapToErrorDetailsDTO(e));
        return dto;
    }

    private List<ErrorResponseDetailsInnerDTO> mapToErrorDetailsDTO(Exception e) {
        if (e instanceof DomainException domainException) {
            return domainException
                    .errors()
                    .entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByKey())
                    .map(entry -> {
                        String domainError = entry.getValue();
                        String field = entry.getKey();

                        return new ErrorResponseDetailsInnerDTO()
                                .field(field)
                                .message(domainError);
                    })
                    .toList();
        }
        return List.of();
    }
}
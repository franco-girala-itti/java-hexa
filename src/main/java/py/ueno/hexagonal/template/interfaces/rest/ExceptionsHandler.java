package py.ueno.hexagonal.template.interfaces.rest;

import com.newrelic.api.agent.NewRelic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import py.ueno.hexagonal.template.domain.exceptions.DomainException;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ErrorResponseDTO;
import py.ueno.hexagonal.template.interfaces.rest.mappers.RestErrorResponseDtoMapper;
import py.ueno.hexagonal.template.logger.MaskException;

import java.util.Map;

@ControllerAdvice
public class ExceptionsHandler {
    private final Logger logger = LoggerFactory.getLogger(ExceptionsHandler.class);
    private final RestErrorResponseDtoMapper errorResponseDtoMapper;

    public ExceptionsHandler(RestErrorResponseDtoMapper errorResponseDtoMapper) {
        this.errorResponseDtoMapper = errorResponseDtoMapper;
    }

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ErrorResponseDTO> handleDomainException(DomainException e) {
        logError("DomainException", e);

        HttpStatusCode httpStatus = HttpStatus.UNPROCESSABLE_ENTITY;
        return ResponseEntity
                .status(httpStatus)
                .body(errorResponseDtoMapper.mapToErrorResponseDTO(e.getMessage(), httpStatus, e));
    }

    @ExceptionHandler(MaskException.class)
    public ResponseEntity<ErrorResponseDTO> handleMaskException(MaskException e) {
        logError("MaskException!", e);

        // NOTE: this is an Infrastructure Exception, so we won't map it as a DomainException
        HttpStatus httpStatus = HttpStatus.UNPROCESSABLE_ENTITY; // It couldn't be masked, and that's why we return 422
        return ResponseEntity
                .status(httpStatus)
                .body(errorResponseDtoMapper.mapToErrorResponseDTO(e.getMessage(), httpStatus, e));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponseDTO> handleUnhandledException(Exception e) {
        logError("Unhandled error!", e);

        HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        return ResponseEntity
                .status(httpStatus)
                .body(errorResponseDtoMapper.mapToErrorResponseDTO("Ups! Something went wrong...", httpStatus, e));
    }

    @ExceptionHandler(HttpMessageConversionException.class)
    public ResponseEntity<ErrorResponseDTO> handleHttpMessageNotReadable(HttpMessageConversionException e) {
        logError("HttpMessageNotReadableException! Malformed request body", e);

        HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
        return ResponseEntity
                .status(httpStatus)
                .body(errorResponseDtoMapper.mapToErrorResponseDTO("Malformed request body", httpStatus, e));
    }

    private void logError(String message, Exception ex) {
        NewRelic.addCustomParameters(
                Map.of(
                        "exceptionType", ex.getClass(),
                        "errorMessage", message
                )
        );
        logger.error(message, ex);
    }
}

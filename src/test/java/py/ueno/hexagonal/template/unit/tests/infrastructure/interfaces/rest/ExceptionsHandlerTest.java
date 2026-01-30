package py.ueno.hexagonal.template.unit.tests.infrastructure.interfaces.rest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConversionException;
import py.ueno.hexagonal.template.domain.exceptions.DomainException;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ErrorResponseDTO;
import py.ueno.hexagonal.template.interfaces.rest.ExceptionsHandler;
import py.ueno.hexagonal.template.interfaces.rest.mappers.RestErrorResponseDtoMapper;
import py.ueno.hexagonal.template.logger.MaskException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class ExceptionsHandlerTest {
    ExceptionsHandler exceptionsHandler;
    RestErrorResponseDtoMapper errorResponseDtoMapper;

    @BeforeEach
    public void setUp() {
        errorResponseDtoMapper = Mockito.mock(RestErrorResponseDtoMapper.class);
        exceptionsHandler = new ExceptionsHandler(errorResponseDtoMapper);
    }

    @Test
    @DisplayName("Given a DomainException, when handleDomainException is called, then returns an ErrorResponseDTO")
    void handleDomainException_whenDomainExceptionThrownThenBadRequestReturns() {
        ErrorResponseDTO errorResponseDTO = Mockito.mock(ErrorResponseDTO.class);
        DomainException domainException = Mockito.mock(DomainException.class);
        HttpStatus httpStatus = Mockito.mock(HttpStatus.class);
        String errorMessage = "message";
        Mockito.when(domainException.getMessage()).thenReturn(errorMessage);
        //Mockito.when(errorCodesMapper.mapToHTTPStatusCode(domainException)).thenReturn(httpStatus);
        Mockito.when(errorResponseDtoMapper.mapToErrorResponseDTO(errorMessage, httpStatus, domainException)).thenReturn(errorResponseDTO);

        ResponseEntity<ErrorResponseDTO> response = exceptionsHandler.handleDomainException(domainException);

        //verify(errorCodesMapper, times(1)).mapToHTTPStatusCode(domainException);
        verify(errorResponseDtoMapper, times(1)).mapToErrorResponseDTO(errorMessage, httpStatus, domainException);
        assertEquals(httpStatus, response.getStatusCode());
        assertEquals(errorResponseDTO, response.getBody());
    }

    @Test
    @DisplayName("Given a MaskException, when handleMaskException is called, then returns an ErrorResponseDTO with BAD_REQUEST")
    void handleMaskException_whenMaskExceptionThrownThenBadRequestReturns() {
        String message = "message";
        HttpStatus httpStatus = HttpStatus.UNPROCESSABLE_ENTITY;
        MaskException exception = new MaskException(message);
        ErrorResponseDTO errorResponseDTO = Mockito.mock(ErrorResponseDTO.class);
        Mockito.when(errorResponseDtoMapper.mapToErrorResponseDTO(message, httpStatus, exception)).thenReturn(errorResponseDTO);

        ResponseEntity<ErrorResponseDTO> response = exceptionsHandler.handleMaskException(exception);

        verify(errorResponseDtoMapper, times(1)).mapToErrorResponseDTO(message, httpStatus, exception);
        assertEquals(httpStatus, response.getStatusCode());
        assertEquals(errorResponseDTO, response.getBody());
    }

    @Test
    @DisplayName("Given a RuntimeException, when handleUnhandledException is called, then returns an ErrorResponseDTO with INTERNAL_SERVER_ERROR")
    public void handleUnhandledExampleException_whenUnknownExceptionThrownThenInternalServerErrorReturns() {
        String message = "Ups! Something went wrong...";
        HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        RuntimeException exception = new RuntimeException("message");
        ErrorResponseDTO errorResponseDTO = Mockito.mock(ErrorResponseDTO.class);
        Mockito.when(errorResponseDtoMapper.mapToErrorResponseDTO(message, httpStatus, exception)).thenReturn(errorResponseDTO);

        ResponseEntity<ErrorResponseDTO> response =
                exceptionsHandler.handleUnhandledException(exception);

        verify(errorResponseDtoMapper, times(1)).mapToErrorResponseDTO(message, httpStatus, exception);
        assertEquals(httpStatus, response.getStatusCode());
        assertEquals(errorResponseDTO, response.getBody());
    }

    @Test
    @DisplayName("Given a HttpMessageNotReadable, when handleHttpMessageNotReadable is called, then returns an ErrorResponseDTO with BAD_REQUEST")
    public void handleHttpMessageNotReadable_whenHttpMessageNotReadableThrownThenBadRequestErrorReturns() {
        String message = "Malformed request body";
        HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
        HttpMessageConversionException exception = new HttpMessageConversionException("message");
        ErrorResponseDTO errorResponseDTO = Mockito.mock(ErrorResponseDTO.class);
        Mockito.when(errorResponseDtoMapper.mapToErrorResponseDTO(message, httpStatus, exception)).thenReturn(errorResponseDTO);

        ResponseEntity<ErrorResponseDTO> response = exceptionsHandler.handleHttpMessageNotReadable(exception);

        verify(errorResponseDtoMapper, times(1)).mapToErrorResponseDTO(message, httpStatus, exception);
        assertEquals(httpStatus, response.getStatusCode());
        assertEquals(errorResponseDTO, response.getBody());
    }
}

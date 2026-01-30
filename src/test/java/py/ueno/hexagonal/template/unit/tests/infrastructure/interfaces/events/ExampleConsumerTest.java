package py.ueno.hexagonal.template.unit.tests.infrastructure.interfaces.events;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.messaging.Message;
import py.ueno.hexagonal.template.interfaces.events.adapters.CreateExampleQueueAdapter;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleMessageAttributesSQSDTO;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;
import py.ueno.hexagonal.template.infrastructure.inbound.CreateExamplePort;
import py.ueno.hexagonal.template.interfaces.events.mappers.ExampleSQSMessageToExampleSQSDTOMapper;
import py.ueno.hexagonal.template.interfaces.events.configurations.AwsSQSListenerConfigurationProperties;
import py.ueno.hexagonal.template.interfaces.events.errors.DeserializationException;
import py.ueno.hexagonal.template.interfaces.events.ExampleConsumer;
import py.ueno.hexagonal.template.interfaces.events.dtos.ExampleSQSMessage;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.*;

public class ExampleConsumerTest {
    private final CreateExampleQueueAdapter exampleHandler = mock(CreateExampleQueueAdapter.class);

    private final ExampleSQSMessageToExampleSQSDTOMapper mapper = mock(ExampleSQSMessageToExampleSQSDTOMapper.class);
    private final AwsSQSListenerConfigurationProperties listenerConfigurationProperties = mock(AwsSQSListenerConfigurationProperties.class);

    private ExampleConsumer exampleConsumer;

    @BeforeEach
    void setUp() {
        exampleConsumer = new ExampleConsumer(exampleHandler, mapper, listenerConfigurationProperties);
    }

    @Test
    @DisplayName("""
            When consuming single messages is NOT enabled
            and Consumer is called,
            then it should NOT call mapper nor handler
            """)
    void testConsumeOff() {
        Message<ExampleSQSMessage> mockMessage = mock(Message.class);
        when(listenerConfigurationProperties.exampleEnabled()).thenReturn(false);

        exampleConsumer.consume(mockMessage);

        verifyNoInteractions(mapper);
        verifyNoInteractions(exampleHandler);
    }

    @Test
    @DisplayName("""
            When consuming single messages is enabled
            and Consumer is called with a valid message,
            then it should call mapper and handler
            """)
    void testConsumeOK() {
        Message<ExampleSQSMessage> mockMessage = mock(Message.class);
        ExampleSQSDTO mockDTO = mock(ExampleSQSDTO.class);
        when(mockDTO.messageId()).thenReturn("1234");
        when(mockDTO.messageAttributes()).thenReturn(new ExampleMessageAttributesSQSDTO("exampleAttribute", "traceId"));
        when(listenerConfigurationProperties.exampleEnabled()).thenReturn(true);
        when(mapper.apply(mockMessage)).thenReturn(mockDTO);

        exampleConsumer.consume(mockMessage);

        verify(mapper).apply(mockMessage);
        verify(exampleHandler).apply(mockDTO);
    }

    @Test
    @DisplayName("""
            When consuming single messages is enabled
            and Consumer is called with an invalid message,
            then it should call the mapper but not the handler
            and the exception should not be re-thrown
            """)
    void testConsumeWithDeserializationException() {
        Message<ExampleSQSMessage> mockMessage = mock(Message.class);
        when(listenerConfigurationProperties.exampleEnabled()).thenReturn(true);
        when(mapper.apply(mockMessage)).thenThrow(new DeserializationException("Deserialization error"));

        exampleConsumer.consume(mockMessage);

        verify(mapper).apply(mockMessage);
        verifyNoInteractions(exampleHandler);
    }

    @Test
    @DisplayName("""
            When consuming single messages is enabled
            and Consumer is called with a valid message
            and handler throws an error,
            then it should re-throw the exception
            """)
    void testConsumeWithRuntimeException() {
        Message<ExampleSQSMessage> mockMessage = mock(Message.class);
        ExampleSQSDTO mockDTO = mock(ExampleSQSDTO.class);
        when(mockDTO.messageId()).thenReturn("1234");
        when(mockDTO.messageAttributes()).thenReturn(new ExampleMessageAttributesSQSDTO("exampleAttribute", "traceId"));
        when(listenerConfigurationProperties.exampleEnabled()).thenReturn(true);
        when(mapper.apply(mockMessage)).thenReturn(mockDTO);
        when(exampleHandler.apply(mockDTO)).thenThrow(new RuntimeException("Handler error"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> exampleConsumer.consume(mockMessage)
        );

        assertEquals("Handler error", exception.getMessage());
        assertInstanceOf(RuntimeException.class, exception);
        verify(mapper).apply(mockMessage);
        verify(exampleHandler).apply(mockDTO);
    }
}

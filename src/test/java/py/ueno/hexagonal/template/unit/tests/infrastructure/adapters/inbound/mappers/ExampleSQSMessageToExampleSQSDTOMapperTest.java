package py.ueno.hexagonal.template.unit.tests.infrastructure.adapters.inbound.mappers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;
import py.ueno.hexagonal.template.interfaces.events.mappers.ExampleSQSMessageToExampleSQSDTOMapper;
import py.ueno.hexagonal.template.interfaces.events.errors.DeserializationException;
import py.ueno.hexagonal.template.interfaces.events.dtos.ExampleSQSMessage;
import py.ueno.hexagonal.template.interfaces.events.dtos.ExampleSQSMessageAttributes;
import py.ueno.hexagonal.template.interfaces.events.dtos.SQSMessageAttribute;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExampleSQSMessageToExampleSQSDTOMapperTest {
    private final ObjectMapper objectMapper = Mockito.mock(ObjectMapper.class);
    private ExampleSQSMessageToExampleSQSDTOMapper mapper;
    private String exampleMessageJSON;

    @BeforeEach
    void setUp() {
        mapper = new ExampleSQSMessageToExampleSQSDTOMapper(objectMapper);
        exampleMessageJSON = "{\"toBeUpdatedExampleField\":\"exampleValue\"}";
    }

    @Test
    @DisplayName("Given a valid event, when the Mapper is called, then it is successfully mapped")
    void testApply_withValidMessage() throws Exception {
        when(objectMapper.readTree(anyString())).thenReturn(new ObjectMapper().readTree(exampleMessageJSON));

        ExampleSQSDTO result = mapper.apply(exampleSQSMessage());

        assertNotNull(result);
        assertEquals("exampleValue", result.message().toBeUpdatedExampleField());
        assertEquals("some-value", result.messageAttributes().exampleAttributeValue());
        assertEquals("1c2118b5-33bd-4347-978c-d8ec8c2d507c", result.messageAttributes().traceId());
        assertEquals("123", result.headers().id());
        assertEquals("1", result.headers().sqsReceiveCount());
    }

    @Test
    @DisplayName("Given an invalid event, when the Mapper is called, then it throws a DeserializationException")
    void testApply_withInvalidMessage() throws Exception {
        Message<ExampleSQSMessage> message = mock(Message.class);
        when(message.getPayload()).thenReturn(new ExampleSQSMessage(
                "Invalid JSON",
                null,
                null,
                null
        ));
        when(objectMapper.readTree(anyString())).thenThrow(new JsonProcessingException("Invalid JSON") {
        });

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> mapper.apply(message)
        );
        assertEquals("Illegal message structure: couldn't deserialize message", exception.getMessage());
        assertInstanceOf(DeserializationException.class, exception);
    }


    private Message<ExampleSQSMessage> exampleSQSMessage() {
        return new Message<>() {
            @Override
            public ExampleSQSMessage getPayload() {
                return new ExampleSQSMessage(
                        exampleMessageJSON,
                        new ExampleSQSMessageAttributes(
                                new SQSMessageAttribute("String", "some-value"),
                                new SQSMessageAttribute("String", "1c2118b5-33bd-4347-978c-d8ec8c2d507c")
                        ),
                        null,
                        "messageId"
                );
            }

            @Override
            public MessageHeaders getHeaders() {
                return new MessageHeaders(Map.of("Id", "123", "Sqs_Msa_ApproximateReceiveCount", "1"));
            }
        };
    }
}
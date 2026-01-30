package py.ueno.hexagonal.template.interfaces.events.mappers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Component;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleHeadersSQSDTO;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleMessageAttributesSQSDTO;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleMessageSQSDTO;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;
import py.ueno.hexagonal.template.interfaces.events.errors.DeserializationException;
import py.ueno.hexagonal.template.interfaces.events.dtos.ExampleSQSMessage;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

@Component
public class ExampleSQSMessageToExampleSQSDTOMapper implements Function<Message<ExampleSQSMessage>, ExampleSQSDTO> {
    private static final Logger logger = LoggerFactory.getLogger(ExampleSQSMessageToExampleSQSDTOMapper.class);
    private final ObjectMapper objectMapper;

    public ExampleSQSMessageToExampleSQSDTOMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public ExampleSQSDTO apply(Message<ExampleSQSMessage> message) {
        try {
            ExampleSQSMessage payload = message.getPayload();

            JsonNode messageNode = objectMapper.readTree(
                    Optional.ofNullable(payload.message()).orElse("")
            );
            ExampleMessageSQSDTO messageDTO = new ExampleMessageSQSDTO(
                    Optional.ofNullable(messageNode.get("toBeUpdatedExampleField"))
                            .map(JsonNode::asText)
                            .orElse(null)
            );

            ExampleMessageAttributesSQSDTO messageAttributes = getExampleMessageAttributesSQSDTO(message);

            MessageHeaders eventHeaders = message.getHeaders();
            ExampleHeadersSQSDTO headers = new ExampleHeadersSQSDTO(
                    eventHeaders.get("Id", String.class),
                    eventHeaders.get("Sqs_Msa_ApproximateReceiveCount", String.class)
            );

            String messageId = Optional.ofNullable(payload.messageId())
                    .orElse(UUID.randomUUID().toString());

            return new ExampleSQSDTO(
                    messageDTO,
                    messageAttributes,
                    headers,
                    messageId
            );
        } catch (JsonProcessingException e) {
            String errorMessage = e.getOriginalMessage();
            String errorLocation = e.getLocation() != null ? e.getLocation().toString() : "Unknown location";
            logger.error("An error occurred while deserializing message at {}: {}", errorLocation, errorMessage, e);
            throw new DeserializationException("Illegal message structure: couldn't deserialize message");
        }
    }

    private static ExampleMessageAttributesSQSDTO getExampleMessageAttributesSQSDTO(Message<ExampleSQSMessage> message) {
        ExampleMessageAttributesSQSDTO messageAttributes;
        if (message.getPayload().messageAttributes().exampleAttributeValue() == null ||
                message.getPayload().messageAttributes().traceId() == null) {
            throw new IllegalArgumentException("Required message attributes are missing: exampleAttributeValue or traceId");
        } else {
            messageAttributes = new ExampleMessageAttributesSQSDTO(
            message.getPayload().messageAttributes().exampleAttributeValue().value(),
            message.getPayload().messageAttributes().traceId().value()
            );
        }
        return messageAttributes;
    }

    public List<ExampleSQSDTO> apply(List<Message<ExampleSQSMessage>> message) {
        return List.of(message.stream().map(this::apply).toArray(ExampleSQSDTO[]::new));
    }
}

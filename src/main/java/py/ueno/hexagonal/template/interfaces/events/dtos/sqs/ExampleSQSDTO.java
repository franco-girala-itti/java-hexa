package py.ueno.hexagonal.template.interfaces.events.dtos.sqs;

public record ExampleSQSDTO(
        ExampleMessageSQSDTO message,
        ExampleMessageAttributesSQSDTO messageAttributes,
        ExampleHeadersSQSDTO headers,
        String messageId
) {
}


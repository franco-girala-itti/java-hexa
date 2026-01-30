package py.ueno.hexagonal.template.interfaces.events.dtos;

public record ExampleSQSMessageAttributes(
        SQSMessageAttribute exampleAttributeValue,
        SQSMessageAttribute traceId
) {
}

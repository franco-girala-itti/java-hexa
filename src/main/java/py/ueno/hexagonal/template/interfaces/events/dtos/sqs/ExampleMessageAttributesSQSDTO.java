package py.ueno.hexagonal.template.interfaces.events.dtos.sqs;

public record ExampleMessageAttributesSQSDTO(
        String exampleAttributeValue,
        String traceId) {
}

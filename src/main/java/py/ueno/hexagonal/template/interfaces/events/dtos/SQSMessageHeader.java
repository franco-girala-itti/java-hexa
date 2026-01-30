package py.ueno.hexagonal.template.interfaces.events.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SQSMessageHeader(
        @JsonProperty("Id") String id,
        @JsonProperty("Sqs_Msa_ApproximateReceiveCount") String sqsReceiveCount
) { }
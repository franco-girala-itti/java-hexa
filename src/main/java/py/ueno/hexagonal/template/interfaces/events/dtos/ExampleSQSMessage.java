package py.ueno.hexagonal.template.interfaces.events.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ExampleSQSMessage(
        @JsonProperty("Message") String message,
        @JsonProperty("MessageAttributes") ExampleSQSMessageAttributes messageAttributes,
        @JsonProperty("Headers") SQSMessageHeader headers,
        @JsonProperty("MessageId") String messageId
        // NOTE: ignored properties that are also available in the message:
        // @JsonProperty("Timestamp") String timestamp,
        // @JsonProperty("Type") String type,
        // @JsonProperty("TopicArn") String topicArn,
        // @JsonProperty("SignatureVersion") String signatureVersion,
        // @JsonProperty("Signature") String signature,
        // @JsonProperty("SigningCertURL") String signingCertURL,
        // @JsonProperty("UnsubscribeURL") String unsubscribeURL
) {
}

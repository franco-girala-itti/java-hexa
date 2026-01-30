package py.ueno.hexagonal.template.interfaces.events.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SQSMessageAttribute(
        @JsonProperty("Type") String type,
        @JsonProperty("Value") String value
) {
}
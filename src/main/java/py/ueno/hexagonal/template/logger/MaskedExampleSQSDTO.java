package py.ueno.hexagonal.template.logger;

import com.fasterxml.jackson.databind.ObjectMapper;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleMessageSQSDTO;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;

import java.util.Optional;

public class MaskedExampleSQSDTO implements MaskedDTO<ExampleSQSDTO> {
    public static final String mask = "****";

    public String toString(ExampleSQSDTO dto) {
        try {
            String toBeUpdatedExampleField = Optional.ofNullable(dto.message().toBeUpdatedExampleField()).orElse("");
            if(toBeUpdatedExampleField.isEmpty()) {
                return new ObjectMapper().writeValueAsString(dto);
            }
            int unmaskedLength = toBeUpdatedExampleField.length() / 2;
            String unmaskedField = toBeUpdatedExampleField.substring(0, unmaskedLength);
            String maskedField = unmaskedField + mask;

            return new ObjectMapper().writeValueAsString(
                    new ExampleSQSDTO(
                            new ExampleMessageSQSDTO(maskedField),
                            dto.messageAttributes(),
                            dto.headers(),
                            dto.messageId()
                    )
            );
        } catch (Exception e) {
            throw new MaskException("Couldn't convert ExampleSQSDTO to JSON");
        }
    }
}

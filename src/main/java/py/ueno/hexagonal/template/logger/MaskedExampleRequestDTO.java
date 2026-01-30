package py.ueno.hexagonal.template.logger;

import com.fasterxml.jackson.databind.ObjectMapper;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;

import java.util.Optional;

public class MaskedExampleRequestDTO implements MaskedDTO<ExampleRequestDTO> {
    public static final String mask = "****";

    public String toString(ExampleRequestDTO dto) {
        try {
            String toBeUpdatedExampleField = Optional.ofNullable(dto.getToBeUpdatedExampleField()).orElse("");
            if(toBeUpdatedExampleField.isEmpty()) {
                return new ObjectMapper().writeValueAsString(dto);
            }
            int unmaskedLength = toBeUpdatedExampleField.length() / 2;
            String unmaskedField = toBeUpdatedExampleField.substring(0, unmaskedLength);

            String maskedField = unmaskedField + mask;
            ExampleRequestDTO obfuscatedDTO = new ExampleRequestDTO().toBeUpdatedExampleField(maskedField);

            return new ObjectMapper().writeValueAsString(obfuscatedDTO);
        } catch (Exception e) {
            throw new MaskException("Couldn't convert ExampleRequestDTO to JSON");
        }
    }
}

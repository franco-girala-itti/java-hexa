package py.ueno.hexagonal.template.unit.tests.infrastructure.utils.logger;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleMessageSQSDTO;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;
import py.ueno.hexagonal.template.logger.MaskException;
import py.ueno.hexagonal.template.logger.MaskedExampleSQSDTO;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;


class MaskedExampleSQSDTOTest {

    MaskedExampleSQSDTO mask = new MaskedExampleSQSDTO();

    @Test
    @DisplayName("Given a DTO with a field to be masked, when toString is called then the field gets masked")
    void test1() {
        ExampleSQSDTO dto = new ExampleSQSDTO(
                new ExampleMessageSQSDTO("1234567890"),
                null,
                null,
                null
        );

        String actual = mask.toString(dto);

        assertEquals("{\"message\":{\"toBeUpdatedExampleField\":\"12345****\"},\"messageAttributes\":null,\"headers\":null,\"messageId\":null}", actual);
    }

    @Test
    @DisplayName("Given NO DTO to be masked, when toString is called then returns an exception")
    void test3() {
        MaskException exception = assertThrows(
                MaskException.class,
                () -> mask.toString(null)
        );
        assertEquals("Couldn't convert ExampleSQSDTO to JSON", exception.getMessage());
    }

    @Test
    @DisplayName("Given a DTO with 1 length field, when toString is called then the field gets masked")
    void test4() {
        ExampleSQSDTO dto = new ExampleSQSDTO(
                new ExampleMessageSQSDTO("1"),
                null,
                null,
                null
        );

        String actual = mask.toString(dto);

        assertEquals("{\"message\":{\"toBeUpdatedExampleField\":\"****\"},\"messageAttributes\":null,\"headers\":null,\"messageId\":null}", actual);
    }
}

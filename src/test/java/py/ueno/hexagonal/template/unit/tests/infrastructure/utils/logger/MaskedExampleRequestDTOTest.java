package py.ueno.hexagonal.template.unit.tests.infrastructure.utils.logger;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;
import py.ueno.hexagonal.template.logger.MaskException;
import py.ueno.hexagonal.template.logger.MaskedExampleRequestDTO;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;


class MaskedExampleRequestDTOTest {

    MaskedExampleRequestDTO mask = new MaskedExampleRequestDTO();

    @Test
    @DisplayName("Given a DTO with a field to be masked, when toString is called then the field gets masked")
    void test1() {
        ExampleRequestDTO dto = new ExampleRequestDTO().toBeUpdatedExampleField("1234567890");

        String masked = mask.toString(dto);

        assertEquals(masked, "{\"toBeUpdatedExampleField\":\"12345****\"}");
    }

    @Test
    @DisplayName("Given NO DTO to be masked, when toString is called then returns an exception")
    void test3() {
        MaskException exception = assertThrows(
                MaskException.class,
                () -> mask.toString(null)
        );
        assertEquals("Couldn't convert ExampleRequestDTO to JSON", exception.getMessage());
    }

    @Test
    @DisplayName("Given a DTO with 1 length field, when toString is called then the field gets masked")
    void test4() {
        ExampleRequestDTO dto = new ExampleRequestDTO().toBeUpdatedExampleField("1");

        String masked = mask.toString(dto);

        assertEquals(masked, "{\"toBeUpdatedExampleField\":\"****\"}");
    }
}

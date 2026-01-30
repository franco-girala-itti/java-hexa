package py.ueno.hexagonal.template.unit.tests.domain.errors;

import org.junit.jupiter.api.Test;
import py.ueno.hexagonal.template.domain.errors.DomainError;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DomainErrorFactoryTest {

    @Test
    public void create_blankErrorCode() {
        DomainError error = DomainErrorFactory.BLANK_ERROR_CODE.create("code");
        assertEquals("code can not be blank", error.message());
        assertEquals(422100, error.errorCode());
    }

    @Test
    public void create_lengthErrorCode() {
        DomainError error = DomainErrorFactory.LENGTH_ERROR_CODE.create("code", "10");
        assertEquals("code can not have more than 10 characters", error.message());
        assertEquals(422101, error.errorCode());
    }

    @Test
    public void create_patternErrorCode() {
        DomainError error = DomainErrorFactory.PATTERN_ERROR_CODE.create("code", "^[a-z0-9]+$");
        assertEquals("code should match ^[a-z0-9]+$", error.message());
        assertEquals(422102, error.errorCode());
    }
}
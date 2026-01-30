package py.ueno.hexagonal.template.unit.tests.domain.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;
import py.ueno.hexagonal.template.domain.exceptions.DomainException;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertEquals;

public class ExampleTest {
    @Test
    public void new_createsANewExampleInstance() {
        var example = new Example("foo");

        Assertions.assertEquals(Example.class, example.getClass());
    }

    @Test
    public void new_throwsAnInvalidExampleExceptionIfExampleFieldIsBlank() {
        DomainException exception = assertThrows(
                DomainException.class,
                () -> new Example("")
        );
        assertEquals("Invalid Example tried to be created", exception.getMessage());
        assertEquals(1, exception.errors().size());
        String domainError = exception.errors().get("code");
        assertEquals("code can not be blank", domainError);
    }

    @Test
    public void new_throwsAnInvalidExampleExceptionIfExampleFieldIsNull() {
        DomainException exception = assertThrows(
                DomainException.class,
                () -> new Example(null)
        );
        assertEquals("Invalid Example tried to be created", exception.getMessage());
        assertEquals(1, exception.errors().size());
        String domainError = exception.errors().get("code");
        assertEquals("code can not be blank", domainError);
    }

    @Test
    public void new_throwsAnInvalidExampleExceptionIfExampleFieldLengthIsLongerThan10() {
        DomainException exception = assertThrows(
                DomainException.class,
                () -> new Example("123abc12345")
        );
        assertEquals("Invalid Example tried to be created", exception.getMessage());
        assertEquals(1, exception.errors().size());
        String domainError = exception.errors().get("code");
        assertEquals("code can not have more than 10 characters", domainError);
    }

    @Test
    public void new_throwsAnInvalidExampleExceptionIfExampleCodeDoesNotMatchesPattern() {
        DomainException exception = assertThrows(
                DomainException.class,
                () -> new Example("123___abc")
        );
        assertEquals("Invalid Example tried to be created", exception.getMessage());
        assertEquals(1, exception.errors().size());
        String domainError = exception.errors().get("code");
        assertEquals("code should match ^[a-z0-9]+$", domainError);
    }

    @Test
    public void doExampleStuff_createsANewExampleInstanceWithItsExampleFieldUpdated() {
        var example = new Example("foo");

        var updatedExample = example.doExampleStuff(new ExampleCode("123"));

        assertEquals(updatedExample.getClass(), Example.class);
        assertEquals(updatedExample.code(), "foo123");
    }
}

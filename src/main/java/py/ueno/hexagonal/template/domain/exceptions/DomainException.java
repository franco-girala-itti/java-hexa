package py.ueno.hexagonal.template.domain.exceptions;


import java.util.HashMap;
import java.util.Map;

public class DomainException extends RuntimeException {
    private final transient Map<String, String> errors = new HashMap<>();

    public DomainException(String message) {
        super(message);
    }

    public Map<String, String> errors() {
        return errors;
    }

    public void add(String fieldName, String domainError) {
        this.errors.put(fieldName, domainError);
    }

    public void throwIfHasErrors() {
        if (!errors.isEmpty()) {
            throw this;
        }
    }
}

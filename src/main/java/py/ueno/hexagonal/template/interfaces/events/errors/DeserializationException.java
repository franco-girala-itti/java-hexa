package py.ueno.hexagonal.template.interfaces.events.errors;

public class DeserializationException extends RuntimeException {
    public DeserializationException(String msg) {
        super(msg);
    }
}

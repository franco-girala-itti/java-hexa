package py.ueno.hexagonal.template.logger;

public interface MaskedDTO<T> {
    default String toString(T t) {
        throw new RuntimeException("Not implemented");
    }
}

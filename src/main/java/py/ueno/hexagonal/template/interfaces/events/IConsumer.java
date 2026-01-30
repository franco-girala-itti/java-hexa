package py.ueno.hexagonal.template.interfaces.events;
import org.springframework.messaging.Message;

import java.util.List;

public interface IConsumer<T> {
    void consume(List<Message<T>> messages);
    void consume(Message<T> message);
}

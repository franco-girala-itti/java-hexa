package py.ueno.hexagonal.template.interfaces.events;

import com.newrelic.api.agent.NewRelic;
import com.newrelic.api.agent.Trace;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import py.ueno.hexagonal.template.interfaces.events.adapters.CreateExampleQueueAdapter;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;
import py.ueno.hexagonal.template.infrastructure.inbound.CreateExamplePort;
import py.ueno.hexagonal.template.interfaces.events.mappers.ExampleSQSMessageToExampleSQSDTOMapper;
import py.ueno.hexagonal.template.interfaces.events.configurations.AwsSQSListenerConfigurationProperties;
import py.ueno.hexagonal.template.interfaces.rest.configurations.MDCKeys;
import py.ueno.hexagonal.template.interfaces.events.errors.DeserializationException;
import py.ueno.hexagonal.template.interfaces.events.dtos.ExampleSQSMessage;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@ConditionalOnProperty(name = "spring.cloud.aws.sqs.enabled", havingValue = "true")
public class ExampleConsumer implements IConsumer<ExampleSQSMessage> {
    private static final Logger logger = LoggerFactory.getLogger(ExampleConsumer.class);
    //private final CreateExamplePort<ExampleSQSDTO, Void> exampleHandler;
    private final CreateExampleQueueAdapter exampleHandler;
    private final ExampleSQSMessageToExampleSQSDTOMapper mapper;
    private final AwsSQSListenerConfigurationProperties listenerConfigurationProperties;

    public ExampleConsumer(
            //@Qualifier("createEventExampleHandler") CreateExamplePort<ExampleSQSDTO, Void> exampleHandler,
            CreateExampleQueueAdapter exampleHandler,
            ExampleSQSMessageToExampleSQSDTOMapper mapper,
            AwsSQSListenerConfigurationProperties listenerConfigurationProperties
    ) {
        this.exampleHandler = exampleHandler;
        this.mapper = mapper;
        this.listenerConfigurationProperties = listenerConfigurationProperties;
    }


    @Override
    @Trace(dispatcher = true)
    @SqsListener(queueNames = "${spring.cloud.aws.listener-options.batch-example.queue}")
    public void consume(List<Message<ExampleSQSMessage>> messages) {
        if (listenerConfigurationProperties.batchExampleEnabled()) {
            // NOTE: depending on your use case you could consume the batch as is, or iterate it.
            // In case of iterating, you could use the following code.
            List<ExampleSQSDTO> dtos = mapper.apply(messages);
            recordMetricsAndUpdateMDC(dtos);
            dtos.forEach(dto -> {
                logger.debug("ExampleBatchListener::consume");
                exampleHandler.apply(dto);
                // NOTE: this is just an example, you shouldn't log after each message processed if not necessary.
                logger.info("ExampleBatchListener consumed - DTO: {}", dto.messageId());
            });
        }
    }

    @Override
    @Trace(dispatcher = true)
    @SqsListener(queueNames = "${spring.cloud.aws.listener-options.example.queue}")
    public void consume(Message<ExampleSQSMessage> message) {
        if (listenerConfigurationProperties.exampleEnabled()) {
            try {
                logger.debug("ExampleListener::consume");
                ExampleSQSDTO dto = mapper.apply(message);
                recordMetricsAndUpdateMDC(dto);
                exampleHandler.apply(dto);
                // NOTE: this is just an example, you shouldn't log after each message processed if not necessary.
                logger.info("ExampleListener consumed - DTO: {}", dto.messageId());
            } catch (DeserializationException exception) {
                NewRelic.addCustomParameters(Map.of(
                        "ERROR_TYPE", "DeserializationException",
                        "ERROR_MESSAGE", exception.getMessage()
                ));
            }
        }
    }

    private static void recordMetricsAndUpdateMDC(ExampleSQSDTO dto) {
        String messageId = dto.messageId();
        MDC.put(MDCKeys.MESSAGE_ID.getValue(), messageId);
        NewRelic.addCustomParameter("messageId", messageId);

        String traceId = dto.messageAttributes().traceId();
        MDC.put(MDCKeys.TRACE_ID.getValue(), traceId);
        NewRelic.addCustomParameter("traceId", traceId);
    }

    private static void recordMetricsAndUpdateMDC(List<ExampleSQSDTO> dtos) {
        // This is not maybe the best way to handle metrics and observability for a batch of messages,
        // but it is a simple way to show how to handle it.
        String messagesIDs = dtos.stream().map(ExampleSQSDTO::messageId).collect(Collectors.joining("-"));
        MDC.put(MDCKeys.MESSAGE_ID.getValue(), messagesIDs);
        NewRelic.addCustomParameter("messageId", messagesIDs);

        String tracesIDs = dtos.stream().map(dto -> dto.messageAttributes().traceId()).collect(Collectors.joining("-"));
        MDC.put(MDCKeys.TRACE_ID.getValue(), tracesIDs);
        NewRelic.addCustomParameter("traceId", tracesIDs);
    }
}

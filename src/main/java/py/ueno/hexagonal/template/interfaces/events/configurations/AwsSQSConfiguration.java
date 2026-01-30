package py.ueno.hexagonal.template.interfaces.events.configurations;

import com.newrelic.api.agent.NewRelic;
import io.awspring.cloud.sqs.config.SqsMessageListenerContainerFactory;
import io.awspring.cloud.sqs.listener.errorhandler.ErrorHandler;
import io.awspring.cloud.sqs.listener.interceptor.MessageInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.messaging.Message;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collection;

@Configuration
@ConditionalOnProperty(name = "spring.cloud.aws.sqs.enabled", havingValue = "true")
public class AwsSQSConfiguration {

    @Bean
    @Profile({"local", "test"})
    SqsAsyncClient sqsAsyncClient(@Value("${spring.cloud.aws.sqs.endpoint}") String endpoint) throws URISyntaxException {
        String sqsAccessKey = "000000000000";
        String sqsSecretKey = "000000000000";
        Region sqsRegion = Region.US_EAST_1;

        URI uri = new URI(endpoint);
        AwsBasicCredentials credentials = AwsBasicCredentials.create(sqsAccessKey, sqsSecretKey);
        return SqsAsyncClient
                .builder()
                .credentialsProvider(StaticCredentialsProvider.create(credentials))
                .region(sqsRegion)
                .endpointOverride(uri)
                .build();
    }

    @Bean
    SqsMessageListenerContainerFactory<Object> defaultSqsListenerContainerFactory(SqsAsyncClient sqsAsyncClient, AwsSQSContainerConfigurationProperties containerOptions) {
        return SqsMessageListenerContainerFactory
                .builder()
                .configure(options -> {
                            options
                                    .maxConcurrentMessages(containerOptions.maxConcurrentMessages())
                                    .maxMessagesPerPoll(containerOptions.maxMessagesPerPoll())
                                    .pollTimeout(containerOptions.pollTimeout())
                                    .maxDelayBetweenPolls(containerOptions.maxDelayBetweenPolls())
                                    .acknowledgementMode(containerOptions.acknowledgementMode())
                                    .acknowledgementOrdering(containerOptions.acknowledgementOrdering());
                            if (containerOptions.messageVisibility() != null) {
                                options.messageVisibility(containerOptions.messageVisibility());
                            }
                        }
                )
                .sqsAsyncClient(sqsAsyncClient)
                .errorHandler(errorHandler())
                .messageInterceptor(messageInterceptor())
                .build();
    }

    @Bean
    public ErrorHandler<Object> errorHandler() {
        return new ErrorHandler<Object>() {
            private static final Logger logger = LoggerFactory.getLogger(ErrorHandler.class);

            @Override
            public void handle(Message<Object> message, Throwable t) {
                logger.error("An error occurred while processing a message with ID: {}", message.getHeaders().getId(), t);
                NewRelic.addCustomParameter("SQS_PROCESSING_ERROR", message.getPayload().toString());
            }

            @Override
            public void handle(Collection<Message<Object>> messages, Throwable t) {
                messages.forEach(message -> {
                    logger.error("An error occurred while processing a message with ID: {}", message.getHeaders().getId(), t);
                    NewRelic.addCustomParameter("SQS_PROCESSING_ERROR", message.getPayload().toString());
                });
            }
        };
    }

    @Bean
    public MessageInterceptor<Object> messageInterceptor() {
        return new MessageInterceptor<>() {
            @Override
            public void afterProcessing(Message<Object> message, Throwable t) {
                MDC.clear();
            }
        };
    }
}

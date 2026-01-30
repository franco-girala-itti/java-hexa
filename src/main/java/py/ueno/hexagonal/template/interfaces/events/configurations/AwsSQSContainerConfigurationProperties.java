package py.ueno.hexagonal.template.interfaces.events.configurations;

import io.awspring.cloud.sqs.listener.acknowledgement.AcknowledgementOrdering;
import io.awspring.cloud.sqs.listener.acknowledgement.handler.AcknowledgementMode;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.Duration;


@Component
@ConditionalOnProperty(name = "spring.cloud.aws.sqs.enabled", havingValue = "true")
@ConfigurationProperties(prefix = "spring.cloud.aws.sqs-container-options")
public class AwsSQSContainerConfigurationProperties {
    private Integer maxConcurrentMessages;
    private Integer maxMessagesPerPoll;
    private Duration pollTimeout;
    private Duration maxDelayBetweenPolls;
    private AcknowledgementMode acknowledgementMode;
    private AcknowledgementOrdering acknowledgementOrdering;
    private Duration messageVisibility;

    // Getters y setters
    public Integer maxConcurrentMessages() {
        return maxConcurrentMessages;
    }

    public void setMaxConcurrentMessages(Integer maxConcurrentMessages) {
        this.maxConcurrentMessages = maxConcurrentMessages;
    }

    public Integer maxMessagesPerPoll() {
        return maxMessagesPerPoll;
    }

    public void setMaxMessagesPerPoll(Integer maxMessagesPerPoll) {
        this.maxMessagesPerPoll = maxMessagesPerPoll;
    }

    public Duration pollTimeout() {
        return pollTimeout;
    }

    public void setPollTimeout(Duration pollTimeout) {
        this.pollTimeout = pollTimeout;
    }

    public Duration maxDelayBetweenPolls() {
        return maxDelayBetweenPolls;
    }

    public void setMaxDelayBetweenPolls(Duration maxDelayBetweenPolls) {
        this.maxDelayBetweenPolls = maxDelayBetweenPolls;
    }

    public AcknowledgementMode acknowledgementMode() {
        return acknowledgementMode;
    }

    public void setAcknowledgementMode(AcknowledgementMode acknowledgementMode) {
        this.acknowledgementMode = acknowledgementMode;
    }

    public AcknowledgementOrdering acknowledgementOrdering() {
        return acknowledgementOrdering;
    }

    public void setAcknowledgementOrdering(AcknowledgementOrdering acknowledgementOrdering) {
        this.acknowledgementOrdering = acknowledgementOrdering;
    }

    public Duration messageVisibility() {
        return messageVisibility;
    }

    public void messageVisibility(Duration messageVisibility) {
        this.messageVisibility = messageVisibility;
    }
}
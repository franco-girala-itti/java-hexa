package py.ueno.hexagonal.template.interfaces.events.configurations;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "spring.cloud.aws.listener-options")
@ConditionalOnProperty(name = "spring.cloud.aws.sqs.enabled", havingValue = "true")
public class AwsSQSListenerConfigurationProperties {
    private BatchExample batchExample;
    private Example example;

    public boolean batchExampleEnabled() {
        return batchExample != null && batchExample.isEnabled();
    }

    public boolean exampleEnabled() {
        return example != null && example.isEnabled();
    }

    public BatchExample getBatchExample() {
        return batchExample;
    }

    public void setBatchExample(BatchExample batchExample) {
        this.batchExample = batchExample;
    }

    public Example getExample() {
        return example;
    }

    public void setExample(Example example) {
        this.example = example;
    }

    public static class BatchExample {
        private boolean enabled;
        private String queue;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getQueue() {
            return queue;
        }

        public void setQueue(String queue) {
            this.queue = queue;
        }
    }

    public static class Example {
        private boolean enabled;
        private String queue;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getQueue() {
            return queue;
        }

        public void setQueue(String queue) {
            this.queue = queue;
        }
    }
}

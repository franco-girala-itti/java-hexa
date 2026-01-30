package py.ueno.hexagonal.template.integration.tests.infrastructure.interfaces.events;

import com.github.tomakehurst.wiremock.client.WireMock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import py.ueno.hexagonal.template.integration.tests.ExampleBaseIT;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.GetQueueUrlRequest;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

import static java.time.Duration.ofMillis;
import static java.time.Duration.ofSeconds;
import static org.awaitility.Awaitility.await;

class ExampleConsumerIT extends ExampleBaseIT {
    @Autowired
    private SqsAsyncClient sqsAsyncClient;
    static private final String CODE = "123";

    static private final String VALID_EVENT = String.format("""
            {
              "MessageId": "a9f74876-8d7d-54ee-bfdd-174b1e570fc6",
              "Message": "{\\"toBeUpdatedExampleField\\":\\"%s\\"}",
              "MessageAttributes": {
                "exampleAttributeValue": {
                  "Type": "String",
                  "Value": "some-value"
                },
                "traceId": {
                  "Type": "String",
                  "Value": "1c2118b5-33bd-4347-978c-d8ec8c2d507c"
                }
              }
            }
            """, CODE);
    static private final String QUEUE_NAME = "my-example-queue";
    private static final String EXTERNAL_ENDPOINT = "/code/" + CODE;

    @Test
    @DisplayName("""
            Given a valid message in the queue
            When the consumer is triggered
            Then the message is processed successfully
            """)
    void testValid() {
        sendEventToSqs(VALID_EVENT, QUEUE_NAME);

        await().atMost(ofMillis(1500)).untilAsserted(() ->
                wireMock.verifyThat(1, WireMock.getRequestedFor(WireMock.urlEqualTo(EXTERNAL_ENDPOINT)))
        );
    }

    @Test
    @DisplayName("""
            Given an invalid message in the queue
            When the consumer is triggered
            Then the message is re-processed until is sent to the DLQ
            """)
    void testInvalid() {
        // TODO
    }

    @Test
    @DisplayName("""
            Given an valid message in the queue
            When the consumer is triggered
            And an internal error is thrown
            Then the message is re-processed
            """)
    void testInternalError() {
        // TODO
    }

    protected void sendEventToSqs(String body, String queueName) {
        try {
            String queueUrl = sqsAsyncClient.getQueueUrl(
                    GetQueueUrlRequest.builder()
                            .queueName(queueName)
                            .build()
            ).get().queueUrl();

            sqsAsyncClient.sendMessage(
                    SendMessageRequest
                            .builder()
                            .queueUrl(queueUrl)
                            .messageBody(body)
                            .build()
            ).join();
        } catch (Exception e) {
            throw new RuntimeException("Could not send event to SQS", e);
        }
    }
}

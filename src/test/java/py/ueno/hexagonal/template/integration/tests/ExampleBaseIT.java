package py.ueno.hexagonal.template.integration.tests;

import com.github.tomakehurst.wiremock.client.WireMock;
import io.restassured.RestAssured;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.BindMode;
import org.testcontainers.containers.localstack.LocalStackContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;
import org.wiremock.integrations.testcontainers.WireMockContainer;
import py.ueno.hexagonal.template.Application;

import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.testcontainers.containers.localstack.LocalStackContainer.Service.SQS;

@Testcontainers
@SpringBootTest(webEnvironment = RANDOM_PORT, classes = {Application.class})
public class ExampleBaseIT {
    @LocalServerPort
    private Integer port;

    @PostConstruct
    private void configure() {
        RestAssured.port = port;
    }

    @Container
    private static final LocalStackContainer localStack =
            new LocalStackContainer(
                    DockerImageName.parse("localstack/localstack:latest")
            ).withServices(
                    SQS
            );

    @Container
    protected static WireMockContainer wireMockContainer =
            new WireMockContainer("wiremock/wiremock")
                    .withClasspathResourceMapping(
                            "wiremock",
                            "/home/wiremock",
                            BindMode.READ_ONLY
                    );

    protected WireMock wireMock = WireMock.create()
            .host(wireMockContainer.getHost())
            .port(wireMockContainer.getFirstMappedPort())
            .build();

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("example.client.url", () -> wireMockContainer.getBaseUrl());

        registry.add("spring.cloud.aws.sqs.endpoint", localStack.getEndpointOverride(SQS)::toString);
    }
}

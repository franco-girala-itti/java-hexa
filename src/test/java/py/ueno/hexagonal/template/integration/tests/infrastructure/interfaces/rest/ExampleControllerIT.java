package py.ueno.hexagonal.template.integration.tests.infrastructure.interfaces.rest;

import com.github.tomakehurst.wiremock.client.WireMock;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;
import py.ueno.hexagonal.template.integration.tests.ExampleBaseIT;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.http.HttpStatus.UNPROCESSABLE_ENTITY;

class ExampleControllerIT extends ExampleBaseIT {
    static private final String v1Endpoint = "/v1/examples";
    static private final String code = "123";
    private static final String EXTERNAL_ENDPOINT = "/code/" + code;

    @Test
    @DisplayName("POST /v1/examples when is called with a valid request then returns OK")
    void post_v1_whenRequestIsOK_thenReturnsOK() {
        given()
                .body(new ExampleRequestDTO().toBeUpdatedExampleField(code))
                .contentType(ContentType.JSON)
                .when()
                .post(v1Endpoint)
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .body("updatedExampleField", CoreMatchers.equalTo("123321"));

        // Assert wiremock was called correctly
        wireMock.verifyThat(1, WireMock.getRequestedFor(WireMock.urlEqualTo(EXTERNAL_ENDPOINT)));
    }

    @Test
    @DisplayName("POST /v1/examples when is called with an invalid request then returns 422")
    void post_v1_tickets_whenRequestIsNotOK_thenReturnsBadRequest() {
        ExampleRequestDTO invalidRequest = new ExampleRequestDTO().toBeUpdatedExampleField("");

        Response response = given()
                .body(invalidRequest)
                .contentType(ContentType.JSON)
                .when()
                .post(v1Endpoint)
                .then()
                .assertThat()
                .statusCode(UNPROCESSABLE_ENTITY.value())
                .extract()
                .response();

        assertThat(response.jsonPath().getString("message"), CoreMatchers.equalTo("Invalid Example tried to be created"));
        assertThat(response.jsonPath().getInt("status"), CoreMatchers.equalTo(UNPROCESSABLE_ENTITY.value()));
        assertThat(response.jsonPath().getString("traceId"), notNullValue());
        Map detail = response.jsonPath().getList("details", Map.class).get(0);
        assertThat(detail.get("code"), CoreMatchers.equalTo("422100"));
        assertThat(detail.get("field"), CoreMatchers.equalTo("code"));
        assertThat(detail.get("message"), CoreMatchers.equalTo("code can not be blank"));

        // Assert wiremock was not called
        wireMock.verifyThat(0, WireMock.getRequestedFor(WireMock.urlEqualTo(EXTERNAL_ENDPOINT)));
    }
}

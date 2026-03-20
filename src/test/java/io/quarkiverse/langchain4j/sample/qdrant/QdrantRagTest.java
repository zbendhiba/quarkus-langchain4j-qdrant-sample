package io.quarkiverse.langchain4j.sample.qdrant;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class QdrantRagTest {

    @Test
    public void testBotEndpoint() {
        given()
                .queryParam("message", "What is the minimum opening deposit for a standard savings account?")
                .when().get("/bot")
                .then()
                .statusCode(200)
                .body(containsString("25"));
    }
}

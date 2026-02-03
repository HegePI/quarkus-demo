package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;

@QuarkusTest
class TodoResourceTest {
    @Test
    void testTodoEndpoint() {
        given()
                .when().get("/todos/1")
                .then()
                .statusCode(200)
                .body(containsString("Buy groceries"));
    }

}
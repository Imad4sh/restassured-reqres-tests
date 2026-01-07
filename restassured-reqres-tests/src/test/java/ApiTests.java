import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.BeforeClass;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTests {

    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void getPost_shouldReturn200AndExpectedBody() {
        given()
                .accept(ContentType.JSON)
                .when()
                .get("/posts/1")
                .then()
                .log() .all()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", not(isEmptyOrNullString()))
                .time(lessThan(2000L));

    }

    @Test
    public void createPost_shouldReturn201AndEchoFields() {
        String requestBody = "{ \"title\": \"morpheus\", \"body\": \"leader\", \"userId\": 1 }";

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .log() .all()
                .statusCode(201)
                .contentType(ContentType.JSON)
                .body("title", equalTo("morpheus"))
                .body("body", equalTo("leader"))
                .body("userId", equalTo(1))
                .body("id", notNullValue())   // JSONPlaceholder returns a generated id (often 101)
                .time(lessThan(2000L));
    }
}

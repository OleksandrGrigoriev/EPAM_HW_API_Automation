package apitesting;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


@Execution(ExecutionMode.CONCURRENT)
public class ApiTestingHomeTask {

    @Test
    @DisplayName("Test 1")
    public void testStatusCode() {
        String endpoint = "https://jsonplaceholder.typicode.com/users";

        var response = given().
                       when().
                           get(endpoint).
                       then();

        response.
                assertThat().
                    statusCode(200);
    }

    @Test
    @DisplayName("Test 2")
    public void testHeaders() {
        String endpoint = "https://jsonplaceholder.typicode.com/users";

        var response =  given().
                        when().
                           get(endpoint).
                        then();

        response.
                assertThat().
                    statusCode(200).
                    header("Content-Type", notNullValue()).
                    header("Content-Type", "application/json; charset=utf-8");
    }

    @Test
    @DisplayName("Test 3")
    void shouldReturnArrayOf10Users() {
        String endpoint = "https://jsonplaceholder.typicode.com/users";

        var response = given().
                when().
                get(endpoint).
                then();

        response.
                assertThat().
                    statusCode(200).
                    body("size()", equalTo(10));
    }
}

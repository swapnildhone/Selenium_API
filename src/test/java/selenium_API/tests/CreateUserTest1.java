package selenium_API.tests;

import org.testng.annotations.Test;
import selenium_API.BaseClasses.RequestSpec;
import selenium_API.BaseClasses.ResponseSpec;
import selenium_API.payloads.User;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateUserTest1 {


    @Test
    public void createUser() {

        User user = new User(
                "John",
                "QA Engineer"
        );

        given()

            .spec(RequestSpec.getRequestSpec())

            .body(user)

        .when()

            .post("/api/users")

        .then()

            .spec(ResponseSpec.getResponseSpec(201))

            .body("name", equalTo("John"))

            .body("job", equalTo("QA Engineer"))

            .body("id", notNullValue());

    }
}

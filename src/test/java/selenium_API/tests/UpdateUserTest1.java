package selenium_API.tests;

import org.testng.annotations.Test;

import selenium_API.BaseClasses.RequestSpec;
import selenium_API.BaseClasses.ResponseSpec;
import selenium_API.payloads.User;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdateUserTest1 {

	@Test
	public void updateUser() {

		User user = new User("David","Senior QA Engineer");

		given()

		.spec(RequestSpec.getRequestSpec())

		.pathParam("id", 2)

		.body(user)

		.when()

		.put("/api/users/{id}")

		.then()

		.spec(ResponseSpec.getResponseSpec(200))

		.body("name", equalTo("David"))

		.body("job", equalTo("Senior QA Engineer"))

		.body("updatedAt", notNullValue());

	}
}

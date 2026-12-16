package selenium_API.utilities;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class ApiUtils {

	// POST Method
	public static Response postRequest(String endpoint,Object payload) {

		return given()
				.header("Content-Type", "application/json")
				.body(payload)
				.when()
				.post(endpoint)
				.then()
				.extract()
				.response();
	}

	// PUT Method
	public static Response putRequest(String endpoint,Object payload,int id) {

		return given()
				.header("Content-Type", "application/json")
				.pathParam("id", id)
				.body(payload)
				.when()
				.put(endpoint)
				.then()
				.extract()
				.response();
	}
}

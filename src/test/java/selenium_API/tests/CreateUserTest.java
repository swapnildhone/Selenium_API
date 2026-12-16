package selenium_API.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import selenium_API.BaseClasses.BaseClass;
import selenium_API.EndPoints.Routes;
import selenium_API.payloads.UserPayload;
import selenium_API.utilities.ApiUtils;

public class CreateUserTest extends BaseClass {

	@Test
	public void createUser() {

		Response response =
				ApiUtils.postRequest(
						Routes.CREATE_USER,
						UserPayload.createUserPayload()
						);

		System.out.println(
				response.asPrettyString()
				);

		// Status Code Validation
		Assert.assertEquals(
				response.getStatusCode(), 201
				);

		// Response Body Validation
		Assert.assertEquals(
				response.jsonPath().getString("name"),
				"John"
				);

		Assert.assertEquals(
				response.jsonPath().getString("job"),
				"QA Engineer"
				);

		System.out.println("POST API Passed");
	}
}

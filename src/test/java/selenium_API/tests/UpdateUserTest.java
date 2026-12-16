package selenium_API.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import io.restassured.response.Response;
import selenium_API.BaseClasses.BaseClass;
import selenium_API.EndPoints.Routes;
import selenium_API.payloads.UserPayload;
import selenium_API.utilities.ApiUtils;

public class UpdateUserTest extends BaseClass {

	@Test
	public void updateUser() {

		int userId = 2;

		Response response =
				ApiUtils.putRequest(
						Routes.UPDATE_USER,
						UserPayload.updateUserPayload(),
						userId
						);

		System.out.println(
				response.asPrettyString()
				);

		// Status Code Validation
		Assert.assertEquals(
				response.getStatusCode(), 200
				);

		// Response Validation
		Assert.assertEquals(
				response.jsonPath().getString("name"),
				"David"
				);

		Assert.assertEquals(
				response.jsonPath().getString("job"),
				"Senior QA Engineer"
				);

		System.out.println("PUT API Passed");
	}
}

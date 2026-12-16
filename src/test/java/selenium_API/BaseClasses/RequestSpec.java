package selenium_API.BaseClasses;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpec {

	public static RequestSpecification getRequestSpec() {

		return new RequestSpecBuilder()

				.setBaseUri("https://reqres.in")

				.addHeader("Content-Type","application/json")

				.addHeader("Accept","application/json")

				.build();
	}
}

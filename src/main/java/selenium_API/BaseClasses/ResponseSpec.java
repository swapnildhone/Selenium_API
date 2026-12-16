package selenium_API.BaseClasses;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.*;

public class ResponseSpec {

    public static ResponseSpecification
    getResponseSpec(int statusCode) {

        return new ResponseSpecBuilder()

                .expectStatusCode(statusCode)

                .expectHeader("Content-Type",containsString("application/json"))

                .build();
    }
}
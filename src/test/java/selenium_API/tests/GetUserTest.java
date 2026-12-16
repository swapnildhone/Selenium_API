package selenium_API.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import selenium_API.BaseClasses.BaseClass;
import selenium_API.EndPoints.Routes;

import static io.restassured.RestAssured.*;

public class GetUserTest extends BaseClass {

    @Test
    public void getUsers() {

    	Response response =
    			given()
    			.when()
    			.get(Routes.GET_USERS)
    			.then()
    			.extract()
    			.response();

    	System.out.println(response.asPrettyString());

    	Assert.assertEquals(response.getStatusCode(), 200);
    }
}
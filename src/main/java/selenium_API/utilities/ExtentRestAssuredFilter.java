package selenium_API.utilities;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import io.restassured.response.Response;
import com.aventstack.extentreports.Status;
import Reports.ExtentManager;

public class ExtentRestAssuredFilter implements Filter {

    @Override
    public Response filter(
            FilterableRequestSpecification request,
            FilterableResponseSpecification responseSpec,
            FilterContext context) {

        if (ExtentManager.getTest() != null) {

            ExtentManager.getTest().log(
                    Status.INFO,
                    "API Method: " + request.getMethod());

            ExtentManager.getTest().log(
                    Status.INFO,
                    "API URL: " + request.getURI());
        }

        Response response =
                context.next(request, responseSpec);

        if (ExtentManager.getTest() != null) {

            ExtentManager.getTest().log(
                    Status.INFO,
                    "Response Status: "
                    + response.getStatusCode());

            ExtentManager.getTest().log(
                    Status.INFO,
                    "Response Body: "
                    + response.getBody().asString());
        }

        return response;
    }
}
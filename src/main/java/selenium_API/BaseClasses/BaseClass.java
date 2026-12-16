package selenium_API.BaseClasses;


import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;
import selenium_API.config.ConfigReader;

public class BaseClass {

	@BeforeClass
	public void setup() {

		ConfigReader.loadConfig();

		RestAssured.baseURI =ConfigReader.getProperty("baseURI");
	}
}

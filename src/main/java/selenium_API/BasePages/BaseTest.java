package selenium_API.BasePages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;

public class BaseTest implements WebDriverProvider {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setup(@Optional("chrome") String browser) {

        WebDriver webDriver = null;

        try {

            switch (browser.toLowerCase()) {

                case "chrome":

                    ChromeOptions chromeOptions = new ChromeOptions();

                    chromeOptions.addArguments("--start-maximized");

                    webDriver = new ChromeDriver(chromeOptions);

                    break;

                case "firefox":

                    FirefoxOptions firefoxOptions = new FirefoxOptions();

                    webDriver = new FirefoxDriver(firefoxOptions);

                    webDriver.manage().window().maximize();

                    break;

                case "edge":

                    EdgeOptions edgeOptions = new EdgeOptions();

                    webDriver = new EdgeDriver(edgeOptions);

                    webDriver.manage().window().maximize();

                    break;

                default:

                    throw new IllegalArgumentException( "Unsupported browser: " + browser);
            }

            driver.set(webDriver);

            System.out.println("Browser: " + browser+ " | Thread: "+ Thread.currentThread().getId());

        } catch (Exception e) {

            if (webDriver != null) {
                webDriver.quit();
            }

            driver.remove();

            throw new RuntimeException("Browser initialization failed: " + browser, e);
        }
    }

    @Override
    public WebDriver getDriver() {
        return driver.get();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        WebDriver webDriver = driver.get();

        try {

            if (webDriver != null) {
                webDriver.quit();
            }

        } finally {

            driver.remove();

            System.out.println("Driver removed from Thread: " + Thread.currentThread().getId());
        }
    }
}
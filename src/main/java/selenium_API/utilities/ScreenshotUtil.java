package selenium_API.utilities;

import java.io.File;
import java.nio.file.Files;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver, String testName) {

        try {

            String folderPath =
                    System.getProperty("user.dir")
                    + "/Screenshots/";

            new File(folderPath).mkdirs();

            String safeName =
                    testName.replaceAll(
                            "[^a-zA-Z0-9_-]", "_");

            String fileName =
                    safeName + "_Thread_"
                    + Thread.currentThread().getId()
                    + "_" + System.currentTimeMillis()
                    + ".png";

            File source =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination =
                    new File(folderPath + fileName);

            Files.copy(
                    source.toPath(),
                    destination.toPath());

            return destination.getAbsolutePath();

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}
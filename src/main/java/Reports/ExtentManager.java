package Reports;

import java.io.File;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    public static synchronized ExtentReports getInstance() {

        if (extent == null) {

            String reportPath =
                    System.getProperty("user.dir")
                    + "/Reports/AutomationReport.html";

            new File(System.getProperty("user.dir") + "/Reports").mkdirs();

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

            spark.config().setDocumentTitle("Hybrid Automation Report");

            spark.config().setReportName("Selenium + RestAssured Execution");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Framework", "Hybrid Framework");

            extent.setSystemInfo("Browser Testing", "Cross Browser");

            extent.setSystemInfo("Execution", "Parallel");

        }

        return extent;
    }

    public static void createTest(String testName) {

        ExtentTest extentTest = getInstance().createTest(testName);

        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void removeTest() {
        test.remove();
    }

    public static void flushReport() {
        getInstance().flush();
    }
}
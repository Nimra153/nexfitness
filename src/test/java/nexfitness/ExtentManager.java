package nexfitness;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter = new ExtentSparkReporter("Reports/NexFitnessReport.html");
            reporter.config().setReportName("NexFitness Automation Report");
            reporter.config().setDocumentTitle("Selenium Automation Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Project", "NexFitness");
            extent.setSystemInfo("Tester", "Nimra Afzal");
            extent.setSystemInfo("Automation", "Selenium WebDriver");
            extent.setSystemInfo("Framework", "TestNG");
            extent.setSystemInfo("Browser", "Chrome");
        }

        return extent;
    }
}
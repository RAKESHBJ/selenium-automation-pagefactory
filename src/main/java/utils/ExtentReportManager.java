package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getReport() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("reports/ExtentReport.html");

        reporter.config().setReportName("Selenium Automation Report");

            extent = new ExtentReports();

            extent.attachReporter(reporter);

        }

        return extent;
    }
}

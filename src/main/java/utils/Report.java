package utils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
public class Report {
    ExtentReports extent;
    public ExtentReports getReport() {
        String path = System.getProperty("user.dir") + "./test-output/ExtentReport.html";
        ExtentSparkReporter spark =
                new ExtentSparkReporter(path);
        spark.config().setReportName("IRCTC Flight Automation Report");
        spark.config().setDocumentTitle("Automation Report");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Manikandan");
        extent.setSystemInfo("Environment", "QA");
        return extent;
    }
}
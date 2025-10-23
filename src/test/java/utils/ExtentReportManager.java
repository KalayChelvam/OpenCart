package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
	
	private static ExtentReports extent;
	
	public static ExtentReports getInstance() {
        if (extent == null) {  // create only once
            String reportPath = System.getProperty("user.dir") + "/reports/extent-report.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("Account Creation");
            spark.config().setDocumentTitle("Automation Report");

            extent = new ExtentReports();  // create only once
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "KC");
            extent.setSystemInfo("Environment", "QA");
        }
        return extent;  // always return the same instance
	}

}

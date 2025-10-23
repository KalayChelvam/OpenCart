package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.DriverManager;
import utils.ExtentReportManager;
import utils.Screenshots;

public class TestNGListener implements ITestListener{

	private static ExtentReports extent = ExtentReportManager.getInstance();
	
	ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();
	
	@Override
	public void onTestStart(ITestResult result) {
		
		ExtentTest test = extent.createTest(result.getMethod().getMethodName());
		testThread.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		testThread.get().log(Status.PASS, "Testcase passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		testThread.get().fail(result.getThrowable());
		
		WebDriver driver  = DriverManager.getDriver();
		String path = Screenshots.takeScreenshot(driver, result.getMethod().getMethodName());
		
		testThread.get().addScreenCaptureFromPath(path);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

}

package firstlect.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import firstlect.resources.ExtentReportng;

public class Listerners extends BaseTest implements ITestListener {
	ExtentReports extent = ExtentReportng.getReportobject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); // thresd safe

	@Override
	public void onTestStart(ITestResult result) {
		// Code to run before each test
		test = extent.createTest(result.getMethod().getMethodName());
		// "Hey, I'm about to start running a test method. Its name is
		// "result.getMethod().getMethodName()". Please start a new section in the
		// report to track it."
		extentTest.set(test);

	}
	// 'extent' is our main ExtentReports object (created using
	// ExtentReportng.getReportobject())
	// It manages the entire test report (the HTML file)

	// 'createTest()' tells ExtentReports to start tracking a new test method.
	// We pass it the name of the method that's about to run using:
	// result.getMethod().getMethodName()
	// Example: if the test method is called 'Firstlect1', this will create a new
	// test entry titled 'Firstlect1'

	// The returned ExtentTest object (which represents this test entry) is saved
	// into the variable 'test'
	// So now we can use 'test' to log info about this specific test throughout the
	// execution

	// ✅ When a test starts, we create a new ExtentTest instance (i.e., a log
	// section in the report)
//	    and associate it with the current thread using extentTest.set(test)

//	    Behind the scenes, ThreadLocal uses the current thread's unique ID as a key
//	    Example: 
//	       Thread-1 => ExtentTest for "ZARA COAT 3"
//	       Thread-2 => ExtentTest for "IPHONE 13 PRO"
//	    So logs won't mix.

	// ✅ Later, in success or failure callbacks, we call extentTest.get()
//	    This retrieves the ExtentTest object **for the current thread**, 
//	    ensuring logs are written in the right test section. 
	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		extentTest.get().fail(result.getThrowable());
		// Get the WebDriver instance from the test class that failed
		// Even though this listener extends BaseTest, it doesn't have direct access to
		// the driver's instance
		// So we use reflection to fetch the 'driver' field from the actual test class
		// instance
		// Explanation step-by-step:
		// - result.getTestClass() ➝ gets the test class (e.g., Firstlect2)
		// - getRealClass() ➝ gets the actual Class object (not a proxy)
		// - getField("driver") ➝ finds the 'driver' variable
		// - get(result.getInstance()) ➝ retrieves the value of 'driver' from the test
		// object

		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String filePath = null;
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// Code to run on skipped test
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// Optional
	}

	@Override
	public void onStart(ITestContext context) {
		// Before <test> tag in TestNG XML
	}

	@Override
	public void onFinish(ITestContext context) {
		// After <test> tag in TestNG XML
		extent.flush();
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		onTestFailure(result); // Treat as regular failure
	}
}

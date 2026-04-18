
package rahulshettyacademy.TestComponnents;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import rahulshettyacademy.resources.ExtentReportNG;

public class Listeners extends BaseTest implements ITestListener {

    ExtentReports extent = ExtentReportNG.getReportObject();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        // ✅ FIX: handle failure even if onTestStart never ran
        ExtentTest test = extentTest.get();
        if (test == null) {
            test = extent.createTest(result.getMethod().getMethodName());
            extentTest.set(test);
        }

        test.fail(result.getThrowable());

        try {
            if (driver != null) {
                String screenshotPath =
                        getScreenshot(result.getMethod().getMethodName(), driver);

                test.addScreenCaptureFromPath(
                        screenshotPath,
                        result.getMethod().getMethodName()
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}

package E2ESeleniumFramework.resusablecomponents;

import SeleniumJavaResources.ExtentReportsNG;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestNGListener;
import org.testng.ITestResult;
import org.testng.ITestListener;

import java.io.IOException;

public class Listeners extends TestComponents implements ITestListener
{
    ExtentTest test;
    ExtentReports extent = ExtentReportsNG.getReportObject();

    ThreadLocal<ExtentTest> extentTest = new ThreadLocal();//Thread Safe

    @Override
    public void onTestStart(ITestResult result)
    {
      test = extent.createTest(result.getMethod().getMethodName());
      extentTest.set(test);//unique thread id(error validationTest--> test
    }

    @Override
    public void onTestSuccess(ITestResult result)
    {
        test.log(Status.PASS,"Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // 1. Log the failure error stack trace in Extent Reports immediately
        extentTest.get().fail(result.getThrowable());

        try {
            // 2. Safely extract the driver instance via reflection
            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());

            if (driver != null) {
                // 3. Take the screenshot and retrieve the file path
                String filePath = getScreenShot(result.getMethod().getMethodName(), driver);

                // 4. Attach the screenshot to the report
                extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
            } else {
                System.out.println("Screenshot skipped: Driver instance was null.");
            }

        } catch (Exception e) {
            // Log the exact reflection/IO issue to the console without crashing the execution block
            System.out.println("Listener failed to capture screenshot for: " + result.getMethod().getMethodName());
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context)
    {
       extent.flush();
    }

}

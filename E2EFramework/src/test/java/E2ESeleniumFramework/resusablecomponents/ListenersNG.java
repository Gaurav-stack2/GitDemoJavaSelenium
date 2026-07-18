package E2ESeleniumFramework.resusablecomponents;

import org.testng.ITestContext;
import org.testng.ITestResult;

import java.io.IOException;

public interface ListenersNG {
    void onTestStart(ITestResult result);

    void onTestSuccess(ITestResult result);

    void onTestFailure(ITestResult result) throws IOException, NoSuchFieldException, IllegalAccessException;

    void onFinish(ITestContext context);
}

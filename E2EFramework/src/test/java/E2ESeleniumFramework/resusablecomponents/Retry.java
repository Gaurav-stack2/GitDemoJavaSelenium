package E2ESeleniumFramework.resusablecomponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer
{
    int count = 0;
    int maxTry = 1;

    @Override
    public boolean retry(ITestResult iTestResult)
    {
        if(count<maxTry)
        {
            count++;
            return true;//write any number of retry, as long as its returning true it will keep trying, once it go outside this loop it will stop.
        }
        return false;
    }
}

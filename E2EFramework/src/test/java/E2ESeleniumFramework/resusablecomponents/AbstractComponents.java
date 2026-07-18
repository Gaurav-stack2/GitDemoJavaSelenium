package E2ESeleniumFramework.resusablecomponents;

import E2ESeleniumFramework.pageobjectmodel.OrdersPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Optional;

import java.time.Duration;

public class AbstractComponents
{
    WebDriver driver;

    //its similar as  = WebElement orderHeaders = driver.findElement(By.cssSelector("[routerlink*='myorders']");
    @FindBy (css = "[routerlink*='myorders']")
    WebElement orderHeaders;

    public AbstractComponents(WebDriver driver)
    {
        this.driver = driver;//this line assignes the driver value to the local variable which can interact with all other methods in the class.
    }

    public OrdersPage goToOrdersPage()
    {
        orderHeaders.click();
        OrdersPage ordersPage = new OrdersPage(driver);
        return ordersPage;
    }

    public void waitForElementToAppear (By findBy)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));//we are waiting for the items to load.
    }

    public void waitForWebElementToAppear (WebElement findBy)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        wait.until(ExpectedConditions.visibilityOf(findBy));//we are waiting for the items to load.
    }


    public void waitForElementToDisappear(WebElement ele)//we need to give webelement type as its driver by
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOf(ele));
    }

}

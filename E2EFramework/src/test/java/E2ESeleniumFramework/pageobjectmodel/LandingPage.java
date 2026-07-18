package E2ESeleniumFramework.pageobjectmodel;

import E2ESeleniumFramework.resusablecomponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponents
{
    WebDriver driver;

    public LandingPage(WebDriver driver)
    {//initialization
        super(driver);//from child to parent we are sending the driver
        this.driver = driver;//the driver is coming from the main standalone program and we are catching is here in abstract class
        PageFactory.initElements(driver,this);
    }

    //PageFactory - page object webElement
    @FindBy(id="userEmail")
    WebElement userEmail; //at run time it will be constructed as driver.find element thing

    @FindBy(id="userPassword")
    WebElement userPassword;

    @FindBy(name="login")
    WebElement submit;

    @FindBy(css = "[class*='flyInOut']")
    WebElement errorMessage;

    public ProductCatalogue loginApplication(String email, String password)
    {
        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        submit.click();
        return new ProductCatalogue(driver);
    }

    public String getErrorMessage()
    {
        waitForWebElementToAppear(errorMessage);
       return errorMessage.getText();
    }

    public void goTo()
    {
        driver.get("https://rahulshettyacademy.com/client");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
    }


}

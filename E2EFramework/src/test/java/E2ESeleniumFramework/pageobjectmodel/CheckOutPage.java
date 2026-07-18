package E2ESeleniumFramework.pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckOutPage
{
    WebDriver driver;

    public CheckOutPage(WebDriver driver)
    {//initialization
        super();
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy (xpath = "//button[contains(text(),'Checkout')]")
    WebElement checkOut;

    @FindBy(css = ".payment__title")
    WebElement TitleCheckOut;

    @FindBy(xpath = "//div[contains(text(),'CVV Code ')]//following-sibling::input")
    WebElement CVV;

    @FindBy(xpath = "//div[contains(text(),'Name on Card ')]//following-sibling::input")
    WebElement name;

    @FindBy(css = ".user__name label")
    WebElement emailText;

    @FindBy(css = "input[placeholder='Select Country']")
    WebElement dropdown;

    @FindBy(css = ".list-group-item" )
    List<WebElement> dropDownList;

    @FindBy(css = ".action__submit")
    WebElement submit;

    public void checkoutOrder(String CVVnumber,String Nametext, String DDOption )
    {
        checkOut.click();
        System.out.println(TitleCheckOut.getText());
        CVV.sendKeys(CVVnumber);
        name.sendKeys(Nametext);
        System.out.println(emailText.getText());
        dropdown.sendKeys(DDOption);
        dropDownList.stream().filter(s->s.findElement(By.cssSelector(".ng-star-inserted")).getText().equalsIgnoreCase(DDOption)).findFirst().ifPresent(WebElement::click);
        submit.click();
    }

}

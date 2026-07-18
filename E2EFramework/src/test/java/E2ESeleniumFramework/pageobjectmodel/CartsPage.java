package E2ESeleniumFramework.pageobjectmodel;

import E2ESeleniumFramework.resusablecomponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class CartsPage  extends AbstractComponents
{

    WebDriver driver;

    public CartsPage(WebDriver driver)
    {//initialization
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

     @FindBy(css = ".fa-shopping-cart")
    WebElement cart;

    @FindBy(tagName = "h1")
    WebElement cartHeader;

    @FindBy(css = ".cartWrap")
    List<WebElement> cartItems;

    @FindBy(css=".ngx-spinner-overlay")
    WebElement overLay;


    public void cartList(String productName)
    {

        cart.click();
        System.out.println(cartHeader.getText());
        cartItems.stream().map(s -> s.findElement(By.tagName("h3")).getText()).forEach(s -> System.out.println(s));//printing the item added in the cart
        boolean match = cartItems.stream().anyMatch(s -> s.findElement(By.tagName("h3")).getText().contains(productName));
        Assert.assertTrue(match);

    }


}

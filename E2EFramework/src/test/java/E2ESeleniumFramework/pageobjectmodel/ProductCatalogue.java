package E2ESeleniumFramework.pageobjectmodel;

import E2ESeleniumFramework.resusablecomponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductCatalogue extends AbstractComponents
{
    WebDriver driver;

    public ProductCatalogue(WebDriver driver)
    {//initialization
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    //PageFactory - page object webElement
    @FindBy(css=".card")
    List<WebElement> products; //at run time it will be constructed as driver.find element thing

    @FindBy(css=".ngx-spinner-overlay")
    WebElement overLay;

    By productsBy =  By.cssSelector(".card");

    By addToCart = By.cssSelector("button.btn.w-10.rounded");

    By toastMessage = By.id("toast-container");

    @FindBy(css = ".fa-shopping-cart")
    WebElement cart;


    public List<WebElement> getProductList()
    {
            waitForElementToAppear(productsBy);
            waitForElementToDisappear(overLay);
            //System.out.println(driver.findElement(By.id("res")).getText());//title of the page
            return products;
    }

    public WebElement getProductByName(String productName)
    {
        //getProductList().stream().map(s->s.findElement(By.tagName("b")).getText()).forEach(s-> System.out.println(s));//printing all the items on the shopping homepage
        WebElement prod = getProductList().stream().filter(item -> item.findElement(By.tagName("b"))
                .getText().contains(productName)).findFirst().orElse(null);
        return prod;
    }

//we cannot apply the page factory within the webelement scope, we can only apply it on driver scope.
    public void addProductToCart(String productName)
    {
        WebElement prod = getProductByName(productName);
        prod.findElement(addToCart).click();
        waitForElementToAppear(toastMessage);
        waitForElementToDisappear(overLay);//calling the method from the abstract class
        cart.click();
    }

}

package E2ESeleniumFramework.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class OrdersPage
{
    WebDriver driver;

    public OrdersPage(WebDriver driver)
    {//initialization
        super();
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy (tagName = "h1")
    WebElement orderingText;

    @FindBy (xpath = "(//tr//td//label)[2]")
    WebElement Orderid;

    @FindBy (xpath = "(//tr//td//label)[1]")
    WebElement OrderHistoryPage;

    @FindBy (tagName = "h1")
    WebElement OrderPageTitle;

    @FindBy (css = "th[scope='row']")
    List<WebElement> OrderList;

    @FindBy (css = "tr td:nth-child(3)")
    List<WebElement> ProductName;

    String OrderId;

    public void Ordering()
    {
        System.out.println(orderingText.getText());
        OrderId = Orderid.getText().split(" ")[1].trim();
        System.out.println(OrderId);
    }

    public void OrderHistoryPage()
    {
        OrderHistoryPage.click();
        System.out.println(OrderPageTitle.getText());
        boolean id = OrderList.stream().map(i->i.getText().trim()).anyMatch(s->s.contains(OrderId));
        OrderList.stream().map(i->i.getText().trim()).filter(s->s.contains(OrderId)).forEach(s-> System.out.println(s));
        Assert.assertTrue(id);
    }

    public Boolean VerifyOrderDisplay(String productName)
    {
        Boolean match = ProductName.stream().anyMatch(s->s.getText().contains(productName));//product name from here is ZARA COAT 3 but we are passing ZARA only so we should use contains not equalsignorecase
        ProductName.stream().map(h->h.getText().split(" ")[0].trim()).findFirst().ifPresent(System.out::println);
        return match;
    }





}

package StepDefinitionsCucumber;

import E2ESeleniumFramework.pageobjectmodel.*;
import E2ESeleniumFramework.resusablecomponents.TestComponents;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;

public class StepDefinitionImplementations extends TestComponents
{
    //creating objects for the classes here so that we can use them anywhere in any method and they are restricted to one method only
    public LandingPage landingPage;
    public ProductCatalogue productCatalogue;
    public CartsPage cartsPage;
    public CheckOutPage checkOutPage;
    public OrdersPage ordersPage;

    @Given("I landed on Ecommerce Page")
    public void I_landed_on_Ecommerce_Page() throws IOException {
//Code
        try {
            landingPage = launchApplication();//this line means "Run launchApplication(), let it create and prepare a LandingPage object, then give that object back to me and store it in the variable landingPage."
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Given("^Logged in with username (.+) and password (.+)$")
    public void Logged_in_unsername_and_password(String username, String password)
    {
        productCatalogue = landingPage.loginApplication(username,password);
    }

    @When("^I add the product (.+) to Cart$")
    public void I_add_product_to_cart(String productName)
    {
        productCatalogue.addProductToCart(productName);
        cartsPage = new CartsPage(driver);//initilialising the driver to use the object of the class in order to use the methods of the class
    }

    @And("^Checkout (.+) and submit the order$")
    public void checkout_submit_order (String productName)
    {
        cartsPage.cartList(productName);
        checkOutPage = new CheckOutPage(driver);

        checkOutPage.checkoutOrder("600", "ABCD", "India");
        ordersPage = new OrdersPage(driver);
    }

    @Then("Confirmation message is displayed on OrdersPage")
    public void Confirmation_message_displayed()
    {
        ordersPage.Ordering();
        ordersPage.OrderHistoryPage();
        driver.close();
    }

    @Then("{string} message is displayed")
            public void something_message_is_displayed(String expectedMessage) throws Throwable
    {
        Assert.assertEquals(expectedMessage,landingPage.getErrorMessage());
        System.out.println(landingPage.getErrorMessage());
        driver.close();
    }




}

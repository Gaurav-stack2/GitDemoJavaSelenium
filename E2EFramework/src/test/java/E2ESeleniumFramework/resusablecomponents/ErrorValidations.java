package E2ESeleniumFramework.resusablecomponents;

import E2ESeleniumFramework.pageobjectmodel.ProductCatalogue;
import net.bytebuddy.build.Plugin;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

//We will build a test strategy where all the same kinda tests will be written in one Java class under different method names. Like Login page has 5 validations Tests, so we will write
//5 methods under 1 java class as Login error validations. so likewise we can club mutliple tests methods under few relevant java class files like end to end flow under one class, product catalogues functionalities under one class.
//Efficient way -> dont write 100 test cases as 100 java classes, make 20 classes and logically club all 100 under them having avg 5 test cases each or more.

public class ErrorValidations extends TestComponents {

    @Test(groups = {"ErrorHandling"} , retryAnalyzer = Retry.class)
    public void LoginErrorValidation() throws IOException
    {
        String productName = "ZARA";
        landingPage.loginApplication("Gaurav.gaurav113@gmail.com", "Abcd123456");
        Assert.assertEquals("Incorrect em or password.",landingPage.getErrorMessage());
        System.out.println(landingPage.getErrorMessage());
    }

//    @Test
//    public  void ProductErrorValidation()  throws IOException
//    {
//        String productName = "ZARA";
//        ProductCatalogue productCatalogue =  landingPage.loginApplication("Gaurav.gaurav113@gmail.com", "Abcd1234");
//        productCatalogue.addProductToCart(productName);//we can use this method only as it calls other methods in it automatically.
//
//        //Cart
//
//        driver.findElement(By.cssSelector(".fa-shopping-cart")).click();
//        System.out.println(driver.findElement(By.tagName("h1")).getText());
//
//        List<WebElement> cartItems = driver.findElements(By.cssSelector(".cartWrap"));
//        cartItems.stream().map(s -> s.findElement(By.tagName("h3")).getText()).forEach(s -> System.out.println(s));//printing the item added in the cart
//
//        boolean match = cartItems.stream().anyMatch(s -> s.findElement(By.tagName("h3")).getText().contains(productName));
//        Assert.assertTrue(match);
//
//    }

}

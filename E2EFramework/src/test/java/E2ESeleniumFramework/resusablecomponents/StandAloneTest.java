package E2ESeleniumFramework.resusablecomponents;

import E2ESeleniumFramework.pageobjectmodel.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class StandAloneTest extends TestComponents {

    String productName = "ZARA COAT 3";

    @Test(dataProvider = "getData", groups = {"Purchase"},  retryAnalyzer = Retry.class)
//to add multiple groups like smoke, sanity by adding another comma and groups
    public void standAlone(HashMap<String, String> input) throws IOException {
        ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
        productCatalogue.addProductToCart(input.get("productName"));//we can use this method only as it calls other methods in it automatically.

        CartsPage cartsPage = new CartsPage(driver);
        cartsPage.cartList(input.get("productName"));

        CheckOutPage checkOutPage = new CheckOutPage(driver);
        checkOutPage.checkoutOrder("600", "ABCD", "India");

        OrdersPage ordersPage = new OrdersPage(driver);
        ordersPage.Ordering();
        ordersPage.OrderHistoryPage();

    }

//    @Test(dependsOnMethods = {"standAlone"})
//    public void OrderHistoryTest() {//To verify ZARA COAT 3 is displaying orders page
//
//        ProductCatalogue productCatalogue = landingPage.loginApplication("Gaurav.gaurav113@gmail.com", "Abcd1234");
//        OrdersPage ordersPage = productCatalogue.goToOrdersPage();//from any page object we can go to the orders page and from there it returns order page object
//        Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
//    }


//Extent Reports

    //providing different data sets to the main test method
    @DataProvider
    public Object[][] getData() throws IOException {

        // 1. Read all datasets from the JSON file
        List<HashMap<String, String>> allData = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\Data\\PurchaseOrder.json");

        // 2. Filter using Streams and convert directly to a 2D Object Array
        return allData.stream()
                .filter(data -> "Y".equalsIgnoreCase(data.get("execute")))
                .map(data -> new Object[]{data})
                .toArray(Object[][]::new);



//.stream():Turns your data list into a conveyor belt of rows.
//
//.filter(...):Drops any row where "execute" is not "Y".Only active rows pass through.
//
//.map(data -> new Object[]{data}):Wraps each individual matching HashMap into a 1D array container Object[](which is what
//        TestNG expects for a single parameter).
//
//.toArray(Object[][]::new):Packages everything up neatly into a final 2D array matrix (Object[][]) automatically
//        matching the exact size of your active rows.

        //return new Object[][]{{data.get(0)}, {data.get(1)}}; //{"Gg56097@gmail.com","Abcd1234","IPHONE 13 PRO"} we are mentioning this two dimensional array as Object datatype bcz this datatype is universal and it can accpet any string,int,float.

    }

    @Test
    public void githubChanges()
    {
        System.out.println("Today merging into newly create develop branch and then pulling and pushing code into it");
        System.out.println("Writing this new line so as to commit to stg then push then other person will retrieve/pull it");
        System.out.println("Writing this 1 new line so as to commit to stg then push then other person will retrieve/pull it");
        System.out.println("Writing this 2 new line so as to commit to stg then push then other person will retrieve/pull it");
        System.out.println("Writing this 3 new line so as to commit to stg then push then other person will retrieve/pull it");
        System.out.println("adding new line here for merging");
    }

    @Test
    public void github2Changes()
    {
        System.out.println("Today merging into newly create develop branch and then pulling and pushing code into it");
        System.out.println("Writing this new line so as to commit to stg then push then other person will retrieve/pull it");
        System.out.println("Writing this 1 new line so as to commit to stg then push then other person will retrieve/pull it");
        System.out.println("Writing this 2 new line so as to commit to stg then push then other person will retrieve/pull it");
        System.out.println("Writing this 3 new line so as to commit to stg then push then other person will retrieve/pull it");
        System.out.println("adding new line here for merging");
        System.out.println("adding more files to merge between branches");
    }


    //Login POM
    //ProductCatalogue productCatalogue = new ProductCatalogue(driver);//by using this method of writing different modules outside and calling them here will make us write new objects for each one of them, so we can write the new objects or return the next screen inside that module only like after landing page products catalogue can be written
    //List<WebElement> allProducts = productCatalogue.getProductList();//here we are catching the list

    //Login
//        driver.findElement(By.id("userEmail")).sendKeys("Gaurav.gaurav113@gmail.com");
//        driver.findElement(By.id("userPassword")).sendKeys("Abcd1234");
//        driver.findElement(By.name("login")).click();

    //Dashboard and adding items to cart

//
//        System.out.println(driver.findElement(By.id("res")).getText());
    //List<WebElement> items = driver.findElements(By.cssSelector(".card"));
    //New Stream method


//        prod.findElement(By.cssSelector("button.btn.w-10.rounded")).click();
//        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ngx-spinner-overlay"))));//as its the spinner we are waiting for it to disappear

    //Normal Method
//        ArrayList<String> products = new ArrayList<String>();
//
//        for (WebElement item : items)
//        {
//           String product =  item.findElement(By.tagName("b")).getText();
//           System.out.println(product);
//           products.add(product);
//
//            item.findElement(By.cssSelector("button.btn.w-10.rounded")).click();//always limit the scope of the find element by using the variable storing items dont use DRIVER.find,it will scan the whole page
//            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
//
//           /* if(products.contains(product))
//           {
//               item.findElement(By.cssSelector("button.btn.w-10.rounded")).click();//always limit the scope of the find element by using the variable storing items dont use DRIVER.find,it will scan the whole page
//               wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));//as the spinner was coming on the top saying product was added so we have to add explicit wait and we can get the class name from the console erros
//                //wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".overlay-container")));
//           }
//            */
//        }


    //Cart

//        driver.findElement(By.cssSelector(".fa-shopping-cart")).click();
//        System.out.println(driver.findElement(By.tagName("h1")).getText());
//
//        List<WebElement> cartItems = driver.findElements(By.cssSelector(".cartWrap"));
//        cartItems.stream().map(s -> s.findElement(By.tagName("h3")).getText()).forEach(s -> System.out.println(s));//printing the item added in the cart
//
//        boolean match = cartItems.stream().anyMatch(s -> s.findElement(By.tagName("h3")).getText().contains(productName));
//        Assert.assertTrue(match);

            /*ArrayList<String> cartProducts = new ArrayList<>();
            for (WebElement cartItem : cartItems)
            {
                String cartPro = cartItem.findElement(By.tagName("h3")).getText();
                System.out.println(cartPro);
                cartProducts.add(cartPro);
            }
             */

    //here we validated that products added from homepage were same as displayed in the cart
    //Assert.assertEquals(products,cartProducts);

    //Checkout
    // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Checkout')]")));//waiting for checkout to load
//        driver.findElement(By.xpath("//button[contains(text(),'Checkout')]")).click();//click checkout button
//        System.out.println(driver.findElement(By.cssSelector(".payment__title")).getText());//grab title text from checkout page
//        driver.findElement(By.xpath("//div[contains(text(),'CVV Code ')]//following-sibling::input")).sendKeys("455");//CVV
//        driver.findElement(By.xpath("//div[contains(text(),'Name on Card ')]//following-sibling::input")).sendKeys("Test");//name
//
//        System.out.println(driver.findElement(By.cssSelector(".user__name label")).getText());//grabbing the email id
//        //dropdown
//        String option = "India";
//        driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys(option);
//        List<WebElement> dropDownList = driver.findElements(By.cssSelector(".list-group-item"));
//        dropDownList.stream().filter(s->s.findElement(By.cssSelector(".ng-star-inserted")).getText().equalsIgnoreCase(option)).findFirst().ifPresent(WebElement::click);//filtering and selecting option using streams and class where text was present
//        //dropOp.findElement(By.tagName("button")).click();
//
//        //Placing the order
//        driver.findElement(By.cssSelector(".action__submit")).click();

//        //Order Page
//        System.out.println(driver.findElement(By.tagName("h1")).getText());//thanks for ordering text
//        String orderID = driver.findElement(By.xpath("(//tr//td//label)[2]")).getText().split(" ")[1].trim();//using xpath traverssing we can get the order id, tag, then inside child, then label then find 3rd in entire page eg - ((//tr//label)[2]second label in entire table
//        System.out.println(orderID);//order id printing, in the above the id returned was not matching with the below id as it was integer or having spaces, so we split and trim
//
//        //matching the order id with order history page
//        driver.findElement(By.xpath("(//tr//td//label)[1]")).click();
//        System.out.println(driver.findElement(By.tagName("h1")).getText());//printing the order history title
//
//        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("th[scope='row']")));
//        List<WebElement> orders = driver.findElements(By.cssSelector("th[scope='row']"));
//        //orders.forEach(o -> System.out.println(o.getText()));
//        boolean id = orders.stream().map(i->i.getText().trim()).anyMatch(s->s.contains(orderID));
//        orders.stream().map(i->i.getText().trim()).filter(s->s.contains(orderID)).forEach(s-> System.out.println(s));
//        Assert.assertTrue(id);


    //we are using Hashmap here to avoid the overburden the system if we have 15 to 20 parameters for data set. we can mention here all of them and use it in our main method by calling them directly using hashmap
//     HashMap<String,String> map = new HashMap<String,String>();
//     map.put("email","Gaurav.gaurav113@gmail.com");
//     map.put("password","Abcd1234");
//     map.put("productName","ZARA COAT 3");
//
//     HashMap<String,String> map1 = new HashMap<String,String>();
//     map1.put("email","Gg56097@gmail.com");
//     map1.put("password","Abcd1234");
//     map1.put("productName","IPHONE 13 PRO");


}

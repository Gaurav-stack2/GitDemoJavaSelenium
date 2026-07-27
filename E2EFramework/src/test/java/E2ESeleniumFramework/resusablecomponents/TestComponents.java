package E2ESeleniumFramework.resusablecomponents;

import E2ESeleniumFramework.pageobjectmodel.LandingPage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class TestComponents {
    public WebDriver driver;
    public LandingPage landingPage;

    public WebDriver intialzeDriver() throws IOException {
        //properties class

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\Gaura\\IdeaProjects\\E2EFramework\\src\\main\\java\\SeleniumJavaResources\\GlobalData.properties");
        prop.load(fis);

        String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");//ternary opertor is better than for loop here

        // prop.getProperty("browser");

        if (browserName.contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if(browserName.contains("headless")) {
                options.addArguments("headless");//to run the chrome in headless mode
            }//to make sure it only runs in headless when we give the command with chrome headless
            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440,900));//to make sure the screen is full screen for headless running
            AbstractComponents abc = new AbstractComponents(driver);
        } else if (browserName.equalsIgnoreCase("firefox")) {
            //firefox
            driver = new FirefoxDriver();
            AbstractComponents abc = new AbstractComponents(driver);
        } else if (browserName.equalsIgnoreCase("edge")) {
            //Edge
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        return driver;
    }

    public List<HashMap<String, String>> getJsonDataToMap(String s) throws IOException {
        //read json to string
        String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir") + "\\src\\test\\java\\Data\\PurchaseOrder.json"));//system.property("user.dir")

        //String to HashMap, external utility Jackson databind
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
        });//it will retrun the hashmap as list {{map},{map1}} like we wanted
        return data;
    }

    public String getScreenShot(String testCaseName, WebDriver driver) throws IOException
    {
        // 1. Cast the driver to TakesScreenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

        // 2. Capture the screenshot file into a temporary source
        File source = ts.getScreenshotAs(OutputType.FILE);

        // 3. Construct the clean destination path
        String destinationPath = System.getProperty("user.dir") + "\\reports\\" + testCaseName + ".png";

        // 4. Copy the file from temporary source to destination folder
        File file = new File(destinationPath);
        FileUtils.copyFile(source, file);
        System.out.println("Writing this 4 new line so as to commit to stg then push then other person will retrieve/pull it");


        // 5. Return the exact absolute path for Extent Reports to look up
        return destinationPath;
    }

    @BeforeMethod(alwaysRun = true)
    //as we should not group these to any single group, we can make them run always in any case.
    public LandingPage launchApplication() throws IOException {
        driver = intialzeDriver();
        landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }


}

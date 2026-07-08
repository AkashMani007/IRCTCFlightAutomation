package base;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class BaseTest {

    protected WebDriver driver;

    @Parameters("browser")
    @BeforeClass
    public void setup(String browser) {

        driver = DriverFactory.getDriver(browser);
        driver.get("https://www.air.irctc.co.in/");
        System.out.println("IRCTC Site Launched");
    }

    @AfterClass
    public void tearDown() {

        driver.quit();

        System.out.println("Browser Closed");
    }
}

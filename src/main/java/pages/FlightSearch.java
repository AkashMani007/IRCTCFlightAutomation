package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

public class FlightSearch {
    WebDriver driver;
    WebDriverWait wait;
    WaitUtils waitUtils;


    By from = By.id("stationFrom");
    By fromOption = By.xpath("//*[@id='ui-id-1']/li[1]/div[1]");
    By to = By.name("To");
    By toOption = By.xpath("//*[@id='ui-id-2']/li[1]/div[1]");
    By date = By.xpath("//*[@id='originDate']");
    By clas = By.id("noOfpaxEtc");
    By search = By.xpath("//div[@class='form-in-custom3']/button");
    By TodayDate = By.xpath("//td/span[contains(@class,'active-red')]");
    By flightNames = By.className("right-searchbarbtm-in");


    public FlightSearch(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.waitUtils = new WaitUtils(driver);
    }


    public void FromCity(String city) throws InterruptedException {
        WebElement fromCity = waitUtils.waitForClickable(from);
        fromCity.click();
        fromCity.sendKeys(city);
        Thread.sleep(500);
        WebElement fromOp = waitUtils.waitForVisible(fromOption);
        fromOp.click();
    }

    public void ToCity(String city) throws InterruptedException {
        WebElement t = waitUtils.waitForClickable(to);
        t.click();
        t.sendKeys(city);
        Thread.sleep(500);
        WebElement to = waitUtils.waitForVisible(toOption);
        to.click();
        Thread.sleep(1000);

    }

    public void Date() throws InterruptedException {
        WebElement cli = driver.findElement(date);
        cli.click();
//        LocalDate today = LocalDate.now();
//        String day = String.valueOf(today.getDayOfMonth());
        WebElement todayDate = waitUtils.waitForClickable(TodayDate);
        todayDate.click();
        Thread.sleep(1000);

    }

    public void selectClass(String travelclass) {
        WebElement t = wait.until(ExpectedConditions.visibilityOf(driver.findElement(clas)));
        t.click();
        Select se = new Select(driver.findElement(By.id("travelClass")));
        se.selectByVisibleText(travelclass);
    }

    public void Search() throws InterruptedException {
        WebElement cl = driver.findElement(search);
        cl.click();
        Thread.sleep(1000);

    }

    public List<WebElement> getFlights() {
        List<WebElement> flightList = null;
        try {
            waitUtils.waitForVisible(flightNames);
            flightList = driver.findElements(flightNames);
        } catch (Exception e) {
            e.getMessage();
        }
        return flightList;
    }
}




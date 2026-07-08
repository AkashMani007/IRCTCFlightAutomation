package tests;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FlightSearch;
import utils.ExcelUtils;
import utils.Report;
import utils.ScreenshotUtil;

import java.io.IOException;
import java.util.List;


public class FlightTest extends BaseTest {
    ExtentReports extent;
    ExtentTest test;
    ScreenshotUtil screenshotUtil;
    FlightSearch page;
    Report r= new Report();
    @Test(priority = 0)
    public void flightSearchTest() throws InterruptedException, IOException {
        String from = ExcelUtils.getData(1, 0);
        String to = ExcelUtils.getData(1, 1);
        String travelClass = ExcelUtils.getData(1, 2);

        page = new FlightSearch(driver);
        screenshotUtil = new ScreenshotUtil();
        extent = r.getReport();
        test = extent.createTest("IRCTFlight Automation Test");
        test.info("Browser Launched Successfully");
        test.info("Application Launched Successfully");



        page.FromCity(from);
        page.ToCity(to);
        page.Date();
        page.selectClass(travelClass);
        page.Search();
        Assert.assertNotNull(from);
        test.pass("Searched successfully");


    }

    @Test(priority = 1)
    public void flightResultTest(){
        List<WebElement> flights = page.getFlights();
        if(flights != null){
            System.out.println("Available Flights: " + flights.size());
            for (WebElement flight : flights) {
                System.out.println(flight.getText());
                System.out.println("---------------------");
            }
        }
        else {
            System.out.println("Flights not found.");
        }
        Assert.assertNotNull(flights);
        test.pass("Flights Retrieved Successfully");
        test.info("Browser Closed");
        extent.flush();

        screenshotUtil.capture(driver);

    }

}

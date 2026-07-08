package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import java.io.File;

public class ScreenshotUtil {

    public static void capture(WebDriver driver) {

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File("./screenshots/IRCTC_Result" + System.currentTimeMillis() + ".png"));
            System.out.println("Screenshot Captured Successfully");
        } catch (Exception e) {
            System.out.println("Screenshot error");
        }
    }
}

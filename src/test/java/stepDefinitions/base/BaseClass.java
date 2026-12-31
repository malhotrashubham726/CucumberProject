package stepDefinitions.base;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;
import pageObjects.Dashboard;
import pageObjects.LoginPage;

import java.io.File;

public class BaseClass {
    protected WebDriver driver;
    public static Logger logger;
    public Dashboard dashboard;
    public LoginPage loginPage;
    public static SoftAssert sa;

    public void initialize() {
        driver = DriverFactory.getDriver();
    }

    public byte[] takeScreenshot() {
//        TakesScreenshot ts = (TakesScreenshot) driver;
//        File source = ts.getScreenshotAs(OutputType.FILE);
//        String targetPath = System.getProperty("user.dir") + "//Screenshots//" + System.currentTimeMillis() + ".png";
//        File destination = new File(targetPath);
//        source.renameTo(destination);
//        return targetPath;

        TakesScreenshot ts = (TakesScreenshot) driver;
        return ts.getScreenshotAs(OutputType.BYTES);
    }
}

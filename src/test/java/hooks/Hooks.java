package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;
import stepDefinitions.base.BaseClass;
import stepDefinitions.base.DriverFactory;
import java.time.Duration;

public class Hooks extends BaseClass {

    @Before
    public void before() {
        driver = new ChromeDriver();
        DriverFactory.setDriver(driver);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        logger = LogManager.getLogger(this.getClass());
        sa = new SoftAssert();
    }

    @After
    public void after(Scenario scenario) {
        try {
            if(scenario.isFailed()) {
                byte[] screenshot = takeScreenshot();
                scenario.attach(screenshot, "image/png", "Failure Screenshot");

                logger.info("Screenshot captured for failed scenario");
            }

            else {
                byte[] screenshot = takeScreenshot();
                scenario.attach(screenshot, "image/png", "Final Pass Screenshot");

                logger.info("Screenshot captured for Passed scenario");
            }
        }

        catch(Exception e) {
            System.out.println(e);
        }

        finally {
            if(driver!=null) {
                driver.quit();
            }
        }
    }
}

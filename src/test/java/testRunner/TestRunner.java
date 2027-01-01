package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "C:\\Users\\K9IN\\IdeaProjects\\AutomationCCBRPractice\\features\\LoginUsingExcel.feature",
        glue = {"stepDefinitions", "hooks"},
        dryRun = false,
        monochrome = true,
        plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
//        tags = "@functional or @sanity"
)

public class TestRunner {
}

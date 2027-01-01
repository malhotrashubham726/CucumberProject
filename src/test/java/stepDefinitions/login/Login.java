package stepDefinitions.login;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.Dashboard;
import pageObjects.LoginPage;
import stepDefinitions.base.BaseClass;
import stepDefinitions.base.DriverFactory;

public class Login extends BaseClass {
    @Given("Navigate to {string}")
    public void navigateTo(String url) {
        driver = DriverFactory.getDriver();
        driver.get(url);

        loginPage=new LoginPage(driver);
        dashboard=new Dashboard(driver);

        sa.assertEquals(true, loginPage.isLoginPageVisible());
    }

    @When("User enters Username {string}")
    public void userEntersUsername(String name) {
        loginPage.setUserName(name);
        logger.info("Enter username "  + name);
    }

    @And("user enters Password {string}")
    public void userEntersPassword(String password) {
        loginPage.setPassword(password);
        logger.info("Entered password");
    }

    @And("Click on Login Button")
    public void clickOnLoginButton() {
        loginPage.clickLoginButton();
        logger.info("Clicked on Login Button");
    }

    @Then("Login gets successful and Dashboard page loaded")
    public void loginGetsSuccessfulAndDashboardPageLoaded() {
        sa.assertEquals(true, dashboard.isDashboardPageVisible());
        sa.assertAll();
        logger.info("Login successful");
    }

    @And("Click on Logout")
    public void clickOnLogout() {
        dashboard.logout();
        logger.info("Logout successfully");
    }

    @Then("Login gets failed")
    public void loginGetsFailed() {
        sa.assertEquals(true, loginPage.isLoginPageVisible());
        logger.error("Login Failed");
    }

    @And("Login Page should be visible")
    public void loginPageShouldBeVisible() {
        sa.assertEquals(true, loginPage.isLoginPageVisible());
        logger.info("Logout successful");
    }
}

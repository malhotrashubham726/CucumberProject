package stepDefinitions.login;

import Utility.ExcelUtility;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObjects.Dashboard;
import pageObjects.LoginPage;
import stepDefinitions.base.BaseClass;
import stepDefinitions.base.DriverFactory;

import java.io.IOException;

public class LoginUsingExcel extends BaseClass {
    ExcelUtility utility;

    @When("User enters valid credentials from Excel and validates the login result")
    public void userEntersValidCredentialsFromExcelAndValidatesTheLoginResult() throws IOException {
        driver = DriverFactory.getDriver();
        utility = new ExcelUtility();
        loginPage = new LoginPage(driver);
        dashboard = new Dashboard(driver);

        String path = System.getProperty("user.dir") + "\\Excel\\LoginData.xlsx";
        String sheetName = "Positive";
        int totalRows = utility.getRowCount(path, sheetName);

        for(int i=1; i<=totalRows; i++) {
            String username = utility.getData(path, sheetName, i, 1);
            loginPage.setUserName(username);

            String password = utility.getData(path, sheetName, i, 2);
            loginPage.setPassword(password);

            loginPage.clickLoginButton();
            sa.assertEquals(true, dashboard.isDashboardPageVisible());

            dashboard.logout();

            sa.assertEquals(true, loginPage.isLoginPageVisible());

            sa.assertAll();
        }

    }

    @When("User enters invalid credentials from Excel and validates the login result")
    public void userEntersInvalidCredentialsFromExcelAndValidatesTheLoginResult() throws IOException, InterruptedException {
        driver = DriverFactory.getDriver();
        utility = new ExcelUtility();
        loginPage = new LoginPage(driver);
        String path = System.getProperty("user.dir") + "\\Excel\\LoginData.xlsx";
        String sheetName = "Negative";
        int totalRows = utility.getRowCount(path, sheetName);

        for(int i=1; i<=totalRows; i++) {
            String username = utility.getData(path, sheetName, i, 1);
            loginPage.setUserName(username);
            logger.info("Login using username " + username);

            String password = utility.getData(path, sheetName, i, 2);
            loginPage.setPassword(password);

            loginPage.clickLoginButton();
            logger.info("Click on Login Button");
            sa.assertEquals(true, loginPage.isLoginPageVisible());

            sa.assertAll();
            Thread.sleep(3000);
        }
    }
}

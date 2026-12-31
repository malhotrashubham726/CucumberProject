package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    By logo = By.xpath("//img[@alt='company-branding']");
    By txtUsername = By.xpath("//input[@name='username' and @placeholder='Username']");
    By txtPwd = By.xpath("//input[@type='password' and @placeholder='Password']");
    By btnLogin = By.xpath("//button[@type='submit'][normalize-space()='Login']");
    By heading = By.xpath("//h5[contains(@class, 'orangehrm-login-title')]");

    public void setUserName(String name) {
        explicitVisibilityWait(txtUsername).clear();
        explicitVisibilityWait(txtUsername).sendKeys(name);
    }

    public void setPassword(String password) {
        explicitVisibilityWait(txtPwd).clear();
        explicitVisibilityWait(txtPwd).sendKeys(password);
    }

    public void clickLoginButton() {
        explicitClickableWait(btnLogin).click();
    }

    public String getHeading() {
        return driver.findElement(heading).getText();
    }

    public boolean isLoginPageVisible() {
        return explicitVisibilityWait(logo).isDisplayed();
    }
}

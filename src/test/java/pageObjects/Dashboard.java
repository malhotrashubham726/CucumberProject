package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashboard extends BasePage {
    public Dashboard(WebDriver driver) {
        super(driver);
    }

    By heading = By.xpath("//h6[contains(@class, 'oxd-text')][normalize-space()='Dashboard']");
    By userprofileDropdown = By.xpath("//i[contains(@class, 'bi-caret-down-fill')]");
    By logoutBtn = By.xpath("//a[normalize-space()='Logout']");

    public boolean isDashboardPageVisible() {
        return explicitVisibilityWait(heading).isDisplayed();
    }

    public void logout() {
        explicitClickableWait(userprofileDropdown).click();
        explicitVisibilityWait(logoutBtn).click();
    }
}

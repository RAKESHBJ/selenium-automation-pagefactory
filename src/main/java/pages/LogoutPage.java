package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import utils.LoggerUtils;

import java.time.Duration;

public class LogoutPage extends BasePage {

    Logger log = LoggerUtils.getLogger(LogoutPage.class);

    // Constructor
    public LogoutPage() {
        PageFactory.initElements(driver, this);
    }

    // Locators using Page Factory
    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuBtn;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutBtn;

    public void logout() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        log.info("\n----------------------------------------------------------- Logout PAGE ------------------------------------------------------");

        log.info("Clicking on the Menu Button");
        menuBtn.click();

        log.info("Waiting for Logout Button to be clickable");
        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));

        log.info("Clicking on Logout Button");
        logoutBtn.click();

        log.info("User logged out successfully");
    }
}
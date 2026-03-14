package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;
import utils.LoggerUtils;

public class LoginPage extends BasePage {

    Logger log = LoggerUtils.getLogger(LoginPage.class);

    // Constructor
    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    // Locators using Page Factory
    @FindBy(id = "user-name")
    private WebElement username;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "login-button")
    private WebElement loginBtn;

    // Actions
    public void enterUsername(String user){
        username.sendKeys(user);
    }

    public void enterPassword(String pass){
        password.sendKeys(pass);
    }

    public void clickLogin(){
        loginBtn.click();
    }

    public void login(String user, String pass){

        log.info("\n----------------------------------------------------------- Login PAGE ------------------------------------------------------");

        log.info("Entering Username");
        enterUsername(user);

        log.info("Entering Password");
        enterPassword(pass);

        log.info("Clicking Login Button");
        clickLogin();
    }
}
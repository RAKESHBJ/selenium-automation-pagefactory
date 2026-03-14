package pages;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import utils.LoggerUtils;

public class CheckoutPage extends BasePage {

    Logger log = LoggerUtils.getLogger(CheckoutPage.class);

    // Constructor
    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(id = "checkout")
    private WebElement checkoutBtn;

    @FindBy(id = "first-name")
    private WebElement firstName;

    @FindBy(id = "last-name")
    private WebElement lastName;

    @FindBy(id = "postal-code")
    private WebElement postalCode;

    @FindBy(id = "continue")
    private WebElement continueBtn;

    @FindBy(id = "finish")
    private WebElement finishBtn;

    // Order confirmation locators
    @FindBy(className = "complete-header")
    private WebElement confirmationMsg;

    @FindBy(id = "back-to-products")
    private WebElement backHomeBtn;

    public void openCart() {

        log.info("Opening cart page");
        cartIcon.click();
    }

    public void clickCheckout() {

        log.info("\n----------------------------------------------------------- CHECKOUT PAGE ------------------------------------------------------");

        log.info("Clicking Checkout button");

        checkoutBtn.click();
    }

    public void enterCheckoutInformation(String fname, String lname, String zip) {

        log.info("Entering checkout information");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOf(firstName)).sendKeys(fname);
        lastName.sendKeys(lname);
        postalCode.sendKeys(zip);
    }

    public void clickContinue() {

        log.info("Clicking Continue");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }

    public void finishOrder() {

        log.info("Clicking Finish");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(finishBtn)).click();
    }

    // ===== Verify Order Confirmation =====

    public String getConfirmationMessage() {

        log.info("Fetching order confirmation message");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions.visibilityOf(confirmationMsg)
        ).getText();
    }

    public void clickBackToProducts() {

        log.info("Clicking Back to Products");

        backHomeBtn.click();
    }
}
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

public class CartsPage extends BasePage {

    Logger log = LoggerUtils.getLogger(CartsPage.class);

    // Constructor
    public CartsPage() {
        PageFactory.initElements(driver, this);
    }

    // Locators using Page Factory
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addToCartBtn;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "inventory_item_name")
    private WebElement cartItem;

    public void addProductToCart() {

        log.info("\n----------------------------------------------------------- CART PAGE ------------------------------------------------------");

        log.info("Adding product to cart");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();

        log.info("Product successfully added to cart");
    }

    public void openCart() {

        log.info("Opening cart page");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public boolean isProductDisplayedInCart() {

        log.info("Checking if product is present in cart");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(ExpectedConditions.visibilityOf(cartItem)).isDisplayed();
    }
}
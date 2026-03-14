package tests;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.CartsPage;
import pages.CheckoutPage;
import pages.LoginPage;
import utils.LoggerUtils;

public class CheckoutTest extends BaseTest {

    Logger log = LoggerUtils.getLogger(CheckoutTest.class);

    @Test
    public void checkoutProcessTest() {

        log.info("\n==================== CHECKOUT TEST STARTED ====================");

        LoginPage login = new LoginPage();

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        log.info("Login successful");

        CartsPage cart = new CartsPage();

        cart.addProductToCart();

        CheckoutPage checkout = new CheckoutPage();

        checkout.openCart();

        checkout.clickCheckout();

        checkout.enterCheckoutInformation(
                "Rakesh",
                "B J",
                "562123"
        );

        checkout.clickContinue();

        checkout.finishOrder();

        // ===== VERIFY ORDER CONFIRMATION =====

        String actualMessage = checkout.getConfirmationMessage();
        String expectedMessage = "Thank you for your order!";

        Assert.assertEquals(actualMessage, expectedMessage, "Order confirmation failed");

        log.info("Order placed successfully - Confirmation verified");

        checkout.clickBackToProducts();

        log.info("\n==================== CHECKOUT TEST COMPLETED ====================");
    }
}
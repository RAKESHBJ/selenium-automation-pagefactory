package tests;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.CartsPage;
import pages.LoginPage;
import utils.LoggerUtils;

public class CartsTest extends BaseTest {

    Logger log = LoggerUtils.getLogger(CartsTest.class);

    @Test
    public void addProductToCartTest() {

        log.info("\n==================== CART TEST STARTED ====================");

        LoginPage login = new LoginPage();

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        log.info("Login successful");

        CartsPage cart = new CartsPage();

        cart.addProductToCart();

        cart.openCart();

        boolean productPresent = cart.isProductDisplayedInCart();

        Assert.assertTrue(productPresent, "Product is NOT present in cart");

        log.info("Product verified in cart successfully");

        log.info("\n==================== CART TEST COMPLETED ====================");
    }
}
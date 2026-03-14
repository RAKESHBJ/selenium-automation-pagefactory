package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.LoginPage;
import pages.ProductsPage;


public class ProductsTest extends BaseTest {

    @Test
    public void viewProductsAndSort() {

        LoginPage login = new LoginPage();

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        ProductsPage products = new ProductsPage();

        // Get page title
        products.getProductPageTitle();

        // Print products before sorting
        products.printAllProductNames();

        // Sort Low → High
        products.sortByLowToHigh();
        products.printProductNamesAndPrices();

        // Sort High → Low
        products.sortByHighToLow();
        products.printProductNamesAndPrices();

        // Sort Name A → Z
        products.sortByNameAToZ();
        products.printProductNamesAndPrices();

        // Sort Name Z → A
        products.sortByNameZToA();
        products.printProductNamesAndPrices();
    }
}
package pages;

import java.util.List;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;
import utils.LoggerUtils;

public class ProductsPage extends BasePage {

    Logger log = LoggerUtils.getLogger(ProductsPage.class);

    // Constructor
    public ProductsPage() {
        PageFactory.initElements(driver, this);
    }

    // Locators using Page Factory
    @FindBy(css = "div[data-test='inventory-item-name']")
    private List<WebElement> productNames;

    @FindBy(css = "div[data-test='inventory-item-price']")
    private List<WebElement> productPrices;

    @FindBy(css = "select[data-test='product-sort-container']")
    private WebElement sortDropdown;

    @FindBy(className = "title")
    private WebElement productTitle;

    
    // -------- Get Product Page Title --------
    public String getProductPageTitle() {

        log.info("\n--------------------------------- Products Page Title-------------------------------------------");

        String title = productTitle.getText();
        log.info("Page Title : {}", title);
        return title;
    }

    // -------- Print All Products --------
    public void printAllProductNames() {

        log.info("\n----------------------------------------------------------- Products PAGE ------------------------------------------------------");

        log.info("\n============================== PRODUCT LIST ====================================================");

        log.info(String.format("%-5s %-35s %10s", "No.", "Product Name", "Price"));
        log.info("------------------------------------------------------------------------------");

        for (int i = 0; i < productNames.size(); i++) {

            String name = productNames.get(i).getText();
            String price = productPrices.get(i).getText();

            log.info(String.format("%-5d %-35s %10s", (i + 1), name, price));
        }
    }

    // -------- Print Product Names with Prices --------
    public void printProductNamesAndPrices() {

        log.info("\n====================== PRODUCT NAMES WITH PRICES =============================");

        log.info("Total Products Found: {}", productNames.size());

        for (int i = 0; i < productNames.size(); i++) {

            String name = productNames.get(i).getText();
            String price = productPrices.get(i).getText();

            log.info("Product: {} | Price: {}", name, price);
        }
    }

    // -------- Generic Sort Method --------
    public void sortProducts(String visibleText) {

        log.info("\n---------------------------------------------------------------------------------------------------------------------------");
        log.info("Sorting Products By : {}", visibleText);
        log.info("\n------------------------------------------------------------------------------");

        Select select = new Select(sortDropdown);
        select.selectByVisibleText(visibleText);
    }

    // -------- Specific Sorting Methods --------
    public void sortByLowToHigh() {
        sortProducts("Price (low to high)");
    }

    public void sortByHighToLow() {
        sortProducts("Price (high to low)");
    }

    public void sortByNameAToZ() {
        sortProducts("Name (A to Z)");
    }

    public void sortByNameZToA() {
        sortProducts("Name (Z to A)");
    }
}
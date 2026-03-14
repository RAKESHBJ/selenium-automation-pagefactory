package base;

import org.openqa.selenium.WebDriver;

import driver.DriverManager;

public class BasePage {

    protected WebDriver driver;

    public BasePage() {
        this.driver = DriverManager.getDriver();
    }
}
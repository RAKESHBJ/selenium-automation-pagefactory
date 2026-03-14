package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.apache.logging.log4j.Logger;

import config.ConfigReader;
import driver.DriverFactory;
import driver.DriverManager;
import utils.LoggerUtils;

public class BaseTest {

    Logger log = LoggerUtils.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {

        log.info("\n==================================================== Test Started =====================================================");

        WebDriver driver = DriverFactory.createDriver(
                ConfigReader.getProperty("browser")
        );

        DriverManager.setDriver(driver);

        DriverManager.getDriver().get(
                ConfigReader.getProperty("url")
        );

        log.info("Browser Launched and URL opened");

    }

    @AfterMethod
    public void tearDown() {

        DriverManager.quitDriver();

        log.info("Browser Closed");

        log.info("\n===================================================== Test Finished ===================================================");

    }
}
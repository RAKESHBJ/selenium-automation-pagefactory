package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.apache.logging.log4j.Logger;

import io.github.bonigarcia.wdm.WebDriverManager;

import utils.LoggerUtils;

public class DriverFactory {

    private static Logger log = LoggerUtils.getLogger(DriverFactory.class);

    public static WebDriver createDriver(String browser) {

        WebDriver driver;

        log.info("Initializing browser: " + browser);

        if (browser.equalsIgnoreCase("chrome")) {

            log.info("Setting up ChromeDriver");

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        } 
        else if (browser.equalsIgnoreCase("edge")) {

            log.info("Setting up EdgeDriver");

            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();

        } 
        else {

            log.error("Unsupported browser: " + browser);

            throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.manage().window().maximize();

        log.info("Browser window maximized");

        return driver;
    }
}
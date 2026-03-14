package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import driver.DriverManager;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {

        LoginPage login = new LoginPage();

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        String title = DriverManager.getDriver().getTitle();

        Assert.assertTrue(title.contains("Swag Labs"));
    }
}
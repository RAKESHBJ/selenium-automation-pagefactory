package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.LoginPage;
import pages.LogoutPage;


public class LogoutTest extends BaseTest {

    @Test
    public void validLogout() {

        LoginPage login = new LoginPage();

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        LogoutPage logout = new LogoutPage();
        logout.logout();  
    }
}
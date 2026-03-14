package utils;

import driver.DriverManager;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.apache.commons.io.FileUtils;

import java.io.File;

public class ScreenshotUtils {

    public static String captureScreenshot(String testName) {

        try {

            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();

            File source = ts.getScreenshotAs(OutputType.FILE);

            String path = "screenshots/" + testName + ".png";

            File destination = new File(path);

            FileUtils.copyFile(source, destination);

            return path;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}
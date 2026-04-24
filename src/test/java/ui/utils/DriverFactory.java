package ui.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class DriverFactory {

    public static WebDriver driver;

    public static WebDriver initDriver() {
        try {
            String gridURL = "http://localhost:4444/wd/hub";
            ChromeOptions options = new ChromeOptions();

            // Try Grid first
            try {
                driver = new RemoteWebDriver(new URL(gridURL), options);
                System.out.println("Running on Selenium Grid");
            } catch (Exception e) {
                System.out.println("Grid not available, running locally...");
                driver = new ChromeDriver();  // fallback
            }

            driver.manage().window().maximize();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
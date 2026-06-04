package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import org.apache.commons.io.FileUtils;

public class ScreenshotExample {

    public static void main(String[] args) {

        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open website
        driver.get("https://www.google.com");

        try {
            // Typecast driver to TakesScreenshot
            TakesScreenshot ts = (TakesScreenshot) driver;

            // Capture screenshot as file
            File src = ts.getScreenshotAs(OutputType.FILE);

            // Destination path
            File dest = new File("screenshots/google.png");

            // Copy file to destination
            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot taken successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Close browser
        driver.quit();
    }
}
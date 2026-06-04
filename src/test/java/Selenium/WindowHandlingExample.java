package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandlingExample {

    public static void main(String[] args) throws InterruptedException {

        // Setup driver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open website
        driver.get("https://demoqa.com/browser-windows");

        // Store parent window
        String parentWindow = driver.getWindowHandle();
        System.out.println("Parent Window: " + parentWindow);

        // Click button to open new window
        driver.findElement(By.id("windowButton")).click();

        // Get all windows
        Set<String> allWindows = driver.getWindowHandles();

        // Loop and switch
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);

                // Perform action in child window
                System.out.println("Child Window Title: " + driver.getTitle());

                // Close child window
                driver.close();
            }
        }

        // Switch back to parent window
        driver.switchTo().window(parentWindow);

        System.out.println("Back to Parent: " + driver.getTitle());

        // Close browser
        driver.quit();
    }
}
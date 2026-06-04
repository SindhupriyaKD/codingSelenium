package Selenium.Screenshot;

import org.testng.annotations.Test;

public class GoogleTest extends TestListener {

    @Test
    public void testGoogle() {
        driver.get("https://www.google.com");

        // Intentional failure to capture screenshot
        if (driver.getTitle().contains("Yahoo")) {
            System.out.println("Pass");
        } else {
            throw new RuntimeException("Title mismatch");
        }
    }
}
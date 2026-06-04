package Selenium.ThreadLocal;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.testng.annotations.Test;

public class TestClass
{
    @Test
    public void threadLocalTest()
    {
        WebDriverManager.chromedriver().setup();
        WebDriver driver= new ChromeDriver();
        driver.get("https://chatgpt.com/");
        LogEntries logs =
                driver.manage().logs().get(LogType.BROWSER);
        for (LogEntry log:logs)
        {
            System.out.println(log.getMessage());
        }
    }
}
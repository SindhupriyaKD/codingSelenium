package Selenium.ThreadLocal;

import org.openqa.selenium.WebDriver;

public class DriverManager
{
    private static ThreadLocal<WebDriver> localDriver=new ThreadLocal<>();

    public static void setLocalDriver(WebDriver driverRef)
    {
        localDriver.set(driverRef);
    }

    public static WebDriver getLocalDriver()
    {
        return localDriver.get();
    }
}

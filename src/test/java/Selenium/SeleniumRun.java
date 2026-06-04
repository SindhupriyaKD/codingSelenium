package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class SeleniumRun
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://chatgpt.com/");
    }

    @Test
    public void stringComppress()
    {
        String s="aaabbcca";
        int count =1;
        for (int i = 0; i < s.length()-1; i++)
        {
            if (s.charAt(i)==s.charAt(i+1))
            {
                count++;
            }
            else
            {
                System.out.println(s.charAt(i) + "---->" + count);
                count = 1;
            }
        }
        System.out.println((s.charAt(s.length()-1)+""+ count));
    }
}

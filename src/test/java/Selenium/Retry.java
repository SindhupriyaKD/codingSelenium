package Selenium;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer
{
    int count= 0;
    int maxRetry=3;
   public boolean retry(ITestResult result)
   {
     Integer code= (Integer) result.getAttribute("statusCode");
       if (count<maxRetry && shouldRetry(code))
       {
           count++;
           return true;
       }
       return false;
   }

   public boolean shouldRetry(int statusCode)
   {
       return statusCode==500||statusCode==503;
   }
}

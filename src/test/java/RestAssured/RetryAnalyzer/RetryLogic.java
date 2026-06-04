package RestAssured.RetryAnalyzer;
import org.bouncycastle.pqc.crypto.newhope.NHSecretKeyProcessor;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.Test;

import java.util.HashMap;

public class RetryLogic
        implements IRetryAnalyzer {

    int count = 0;

    int maxRetry = 2;

    @Override

    public boolean retry(
            ITestResult result) {

        int code =
                ApiUtil.getStatusCode();

        // retry only for
        // server errors

        if((code == 500
                || code == 501
                || code == 503)

                && count < maxRetry) {

            count++;

            System.out.println(
                    "Retrying due to status code : "
                            + code);

            return true;
        }

        return false;
    }

    public static void main(String[] args)
    {
        HashMap map = new HashMap<>();
        map.put("Java", "program");
        map.put("Java", "not");
        map.put("", "");
        map.put("", "");
        System.out.println(map);
    }

    @Test
    public void test()
    {
        String s= "caabbc";

        for(int i=0;i<s.length();i++)
        {
            for (int j = i+1; j <=s.length(); j++)
            {
                String substring=s.substring(i,j);
                StringBuilder sb = new StringBuilder(substring);
                if (sb.reverse().toString().equals(substring))
                {
                    System.out.println(substring+ " is a Palindrome");
                }
                else
                    System.out.println(substring + " Not a Palindrome");
            }
        }

    }
}
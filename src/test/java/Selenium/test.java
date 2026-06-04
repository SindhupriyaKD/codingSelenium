package Selenium;

import org.testng.annotations.Test;

public class test
{

    public static void main(String[] args)
    {
        int[] a = {1, 2, 3, 4, 5};
        int n = 2;
        for (int i = 0; i < n; i++)
        {
            int first = a[0];
            for (int j = 0; j <a.length-1 ; j++)
            {
                a[j]=a[j+1];
            }
            a[a.length-1]=first;
        }
        for (int num:a)
        {
            System.out.print(num);
        }
    }

    @Test
    public void leftRotate()
    {
        int[] a = {1,2,3,4,5};
        int n=3;
        for(int i=0; i<n;i++)
        {
            int last = a[0];
            for(int j=a.length-2;j>=0;j++)
            {
                a[j+1]=a[j];
            }
            a[a.length-1]=last;
        }

        for (int num:a)
        {
            System.out.print(num);
        }
    }
}

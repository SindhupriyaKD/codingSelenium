package JavaPrograms;

import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayRotate
{
    @Test
    public void leftRotate()
    {
        int[] a = {1, 2, 3, 4, 5}; // 0/p = {34512}
        int n = 2;
        for (int i = 0; i < n; i++)
        {
            int first = a[0];
            for (int j = 0; j < a.length - 1; j++)
            {
                a[j] = a[j + 1];
            }
            a[a.length - 1] = first;
        }
        for (int i = 0; i < a.length; i++)
        {
            System.out.print(a[i]);
        }
    }

    @Test
    public void rightRotate()
    {
        int[] a = {1, 2, 3, 4, 5,}; // o/p = 45123
        int n = 2;
        for (int i = 0; i < n; i++)
        {
            int last = a[a.length - 1];
            for (int j = a.length - 1; j > 0; j--)
            {
                a[j] = a[j - 1];
            }
            a[0] = last;
        }

        for (int i = 0; i < a.length; i++)
        {
            System.out.print(a[i]);
        }
    }

    @Test
    public void zerosLeft()
    {
        int[] a = {1, 3, 4, 0, 6, 7, 0, 6}; // [1, 3, 4, 6, 7, 6, 0, 0]
        int[] b = new int[a.length];

        int index = 0;
        for (int i = 0; i < a.length; i++)
        {
            if (a[i] != 0)
            {
                b[index] = a[i];
                index++;
            }
        }

        System.out.println(Arrays.toString(b));
    }

    @Test
    public void zerosRight()
    {
        int[] a = {1, 3, 4, 0, 6, 7, 0, 6}; //[0, 0, 6, 7, 6, 4, 3, 1]
        int[] b = new int[a.length];

        int index = a.length - 1;
        for (int i = 0; i < a.length; i++)
        {
            if (a[i] != 0)
            {
                b[index] = a[i];
                index--;
            }
        }

        System.out.println(Arrays.toString(b));
    }

    @Test
    public void left()
    {
        int[] a = {1, 2, 3, 4, 5};
        int n = 2;
        for (int i = 0; i < n; i++)
        {
            int last = a[a.length - 1];
            for (int j = a.length - 1; j > 0; j--)
            {
                a[j] = a[j - 1];
            }
            a[0] = last;
        }
        System.out.println(Arrays.toString(a));
    }

    @Test
    public void missingPositive()
    {
        int[] nums = {3, 4, -1, 1};

        List<Integer> list = new ArrayList<>();

        for (int num : nums)
        {
            list.add(num);
        }

        int i = 1;

        while (list.contains(i))
        {
            i++;
        }

        System.out.println(i);
    }
}

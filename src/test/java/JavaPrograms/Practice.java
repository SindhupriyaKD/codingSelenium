package JavaPrograms;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class Practice
{
    @Test
    public void rightRotate()
    {
        String str = "java selenium java api selenium";
        String[] words=str.split(" ");
        String max=words[0];
        for (String word :words)
        {
            if (word.length()>max.length())
            {
                max=word;
            }
        }
        System.out.print("Longest is "+ max + " Length is "+ max.length());

    }
}

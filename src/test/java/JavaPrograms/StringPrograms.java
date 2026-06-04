package JavaPrograms;

import org.testng.annotations.Test;

import java.util.*;

public class StringPrograms
{
    @Test
    public static void reverseAString()
    {
        String s = "sindhu";
        String rev = "";
        for (int i = 0; i < s.length(); i++)
        {
            rev = s.charAt(i) + rev;
        }
        System.out.println(rev);
    }

    @Test
    public void palindromeString()
    {
        String s = "sindhu";
        String rev = "";
        for (int i = 0; i < s.length(); i++)
        {
            rev = s.charAt(i) + rev;
        }
        System.out.println(rev);
        if (s.equals(rev))
        {
            System.out.println("The give String is Palindrome");
        } else
            System.out.println("The give String is not a Palindrome");
    }

    @Test
    public void reverseStringUsingStringBuilder()
    {
        String s = "sindhu";
        StringBuilder sb = new StringBuilder(s);
        System.out.println(sb.reverse());
        if ((sb.reverse()).equals(s))
        {
            System.out.println("The give String is Palindrome");
        } else
            System.out.println("The give String is not a Palindrome");
    }

    @Test
    public void countOccuranceOfCharacter()
    {
        String s = "sindhu";
        int count = 0;
        for (int i = 0; i < s.length(); i++)
        {
            if (s.charAt(i) == 'n')
            {
                count++;
            }
        }
        System.out.println("occurance of n is " + count);
    }

    @Test
    public void countWords()
    {
        String str = "Java Selenium API";
        String[] words = str.split(" ");
        System.out.println(words.length);
    }

    @Test
    public void removeSpace()
    {
        String str = "Java Selenium    API";
        System.out.println(str.replaceAll("\\s+", ""));
        /*
        Explanation:
        \\s → matches any whitespace
        + → one or more occurrences
         */
    }

    @Test
    public void anagram()
    {
        String s1 = "sit";
        String s2 = "tis";

        char[] a = s1.toCharArray();
        char[] b = s1.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b))
        {
            System.out.println("Anagram");
        } else
            System.out.println("Not");
    }

    @Test
    public void reverseEachWord()
    {
        String str = "Java Selenium";
        String[] words = str.split(" ");
        for (String word : words)
        {
            String rev = "";
            for (int i = 0; i < word.length(); i++)
            {
                rev = word.charAt(i) + rev;
            }
            System.out.print(rev + " ");
        }
    }

    @Test
    public void convertStringToInteger()
    {
        String str = "100";
        int num = Integer.parseInt(str);
        System.out.println(num);
    }

    @Test
    public void countOccuranceOfEachCharacter()
    {
        String str = "selenium";
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : str.toCharArray())
        {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println(map);
    }

    @Test
    public void firstNonRepeatedCharacter()
    {
        String str = "swissig";
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray())
        {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : map.keySet())
        {
            if (map.get(c) == 1)
            {
                System.out.println(c);
                break; // break is used to get only 1 st character which is non repeated
            }
        }

        // Using EntrySet
        for (Map.Entry<Character, Integer> entry : map.entrySet())
        {
            if (entry.getValue() == 1)
            {
                System.out.println(entry.getKey() + "--->" + entry.getValue());
                break;
            }
        }
    }

    @Test
    public void removeDuplicateCharacters()
    {
        String s = "selenium";
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        for (char c : s.toCharArray())
        {
            set.add(c);
        }
        System.out.println(set);
    }

    @Test
    public void findDuplicateWords()
    {
        String str = "java selenium java api selenium";
        String[] words = str.split(" ");
        HashMap<String, Integer> map = new HashMap<>();
        for (String word : words)
        {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        System.out.println(map);

        for (String word : map.keySet())
        {
            if (!(map.get(word) == 1))
            {
                System.out.println(word);
                //break;-> To find First duplicate word
            }
        }

        //Using Entry Set
        for (Map.Entry<String, Integer> entry : map.entrySet())
        {
            if (entry.getValue() == 1)
            {
                System.out.println(entry.getKey() + "--->" + entry.getValue());
            }
        }
    }

    @Test
    public void countNoOfWords()
    {
        String str = "Java Selenium API Testing";
        String[] words = str.split(" ");
        System.out.println(words.length);
    }

    @Test
    public void reverseEachWordUsingStringBuilder()
    {
        String str = "Java Selenium";
        String[] words = str.split(" ");
        for (String word : words)
        {
//            String rev="";
//            for (int i = 0; i < word.length(); i++)
//            {
//                rev=word.charAt(i)+rev;
//            }
//            System.out.print(rev + " ");
            System.out.print(new StringBuilder(word).reverse() + " ");
        }
    }

    @Test
    public void removeSpaces()
    {
        String str = "Java   Selenium";
        System.out.println(str.replaceAll(" ", ""));
        System.out.println(str.replaceAll("\\s", ""));
    }

    @Test
    public void stringContainsOnlyDigits()
    {
        String str = "12345";
        System.out.println(str.matches("\\d+"));
    }

    @Test
    public void longestWord()
    {
        String str = "Java Selenium Automation Testing";
        String[] words = str.split(" ");
        String longest = words[0];
        for (String word : words)
        {
            if (word.length() > longest.length())
            {
                longest = word;
            }
        }
        System.out.println("Longest word is " + longest + " and the length is " + longest.length());
    }

    @Test
    public void printAllElementsInArray()
    {
        String[] arr = {"Java"
                ,
                "Selenium"
                ,
                "API"};

        for (String word : arr)
        {
            System.out.println(word);
        }
    }

    @Test
    public void lengthOfEachString()
    {
        String[] arr = {"Java"
                ,
                "Automation"
                ,
                "Test"};

        for (String word : arr)
        {
            System.out.println("Length of " + word + " is " + word.length());
        }
    }

    @Test
    public void longestStringInArray()
    {
        String[] arr = {"Java"
                ,
                "Selenium"
                ,
                "API Testing"};
        String longest = arr[0];
        for (String word : arr)
        {
            if (word.length() > longest.length()) // for shortest if (word.length()<longest.length())
            {
                longest = word;
            }
        }
        System.out.println(longest);
    }

    @Test
    public static void substringLength()
    {
        String s = "aavvvaaccm2"; // get all substring -> rev-> check length only if palindrome and get the largest palindrome length
        String output = "";
        for (int i = 0; i < s.length(); i++)
        {
            for (int j = i + 1; j <= s.length(); j++)
            {
                String str = s.substring(i, j);
                StringBuilder build = new StringBuilder(str);

                if (str.equals(build.reverse().toString()))
                {
                    if (output.length() < str.length())
                    {
                        output = str;
                    }
                }

            }
        }

        System.out.println(output);
    }

    @Test
    public static void stringCompress()
    {
        String s = "aaavvcccdgga"; // a=3,v=2,c=3,d=1,g=2, a=1
        int count = 1;
        for (int i = 0; i < s.length() - 1; i++)
        {
            if (s.charAt(i) == s.charAt(i + 1))
            {
                count++;
            } else
            {
                System.out.println(s.charAt(i) + "" + count);
                count = 1;

            }
        }
        System.out.println(s.charAt(s.length() - 1) + "" + count);
    }

    @Test
    public void groupByLength()
    {
        String[] arr = {
                "bccd", "abbc", "czt",
                "dau", "hgfav",
                "treis", "a", "c", "e"
        };

        Map<Integer, List<String>> map =
                new LinkedHashMap<>();

        for (String str : arr)
        {
            int len = str.length();

            if (!map.containsKey(len))
            {
                map.put(len, new ArrayList<>());
            }

            map.get(len).add(str);
        }

        for (List<String> list : map.values())
        {
            System.out.println(list);
        }
    }

    @Test
    public void balanceString()
    {
        String s = "{}()[]{([])}";

        ArrayList<Character> al = new ArrayList();

        for (int i = 0; i < s.length(); i++)
        {
            if (al.size() > 0 && ((s.charAt(i) == '}' && al.get(al.size() - 1) == '{')
                    || (s.charAt(i) == ']' && al.get(al.size() - 1) == '[')
                    || (s.charAt(i) == ')' && al.get(al.size() - 1) == '(')))
            {
                al.remove(al.size() - 1);
            } else
            {
                al.add(s.charAt(i));
            }
        }
        if (al.size() == 0)
        {
            System.out.println("String is Balanced");
        } else
        {
            System.out.println("String is not Balanced");
        }
    }

    @Test
    public void StringBal()
    {
        String s = "{}()[]{([])";
        ArrayList<Character> list = new ArrayList<>();
        for (char c : s.toCharArray())
        {
            if (list.size()>0 && ((c=='}') && list.get(list.size()-1)=='{') || ((c==')') && list.get(list.size()-1)=='(') || ((c==']') && list.get(list.size()-1)=='['))
            {
                list.remove(list.size()-1);
            }
            else
                list.add(c);
        }
        if (list.size()==0)
        {
            System.out.println("String is Balanced");
        }
        else
        {
            System.out.println("String is not Balanced");
        }
    }
}

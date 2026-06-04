import java.util.ArrayList;

public class GojekJavaProgram
{

    public static void main(String[] args)
    {
        String s = "{(})[]";
        ArrayList<Character> list = new ArrayList<>(); // {
        for (int i=0; i<s.length();i++)
        {
            if (list.size()>0 && (s.charAt(i)=='{' && list.get(i)=='}') || (s.charAt(i)=='(' && list.get(i)==')') || (s.charAt(i)=='[' && list.get(i)==']'))
            {
                list.remove(list.size()-1);
            }
            else
                list.add(s.charAt(i));
        }
        if (list.size()==0)
        {
            System.out.println("The given String is Balanced");
        }
        else
            System.out.println("The given String is not Balanced");
    }
}

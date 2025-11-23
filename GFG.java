 import java.util.ArrayList;
 import java.util.*;
 /*public class GFG
 {
    public static void main(String args[])
    {
        int arr[] = {1, 2, 1, 3, 5, 1};
        int target = 1;

        ArrayList<Integer> list = new ArrayList<Integer>();

        for(int x : arr)
       {
        if(x != target)
        {
            list.add(x);
        }
       }
       System.out.println("Array after Removing all occurence of "+target+":"+list);
    }
 }*/
/*public class GFG
{
    public void checkPalindrome(String s)
    {
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        if(s.equalsIgnoreCase(sb.toString()))
        {
            System.out.println( s +" "+"String is Palindrome");
        }
        else
         {
            System.out.println(s +"  "+"String is not Palindrome");
         }
    }
    public static void main (String args[])
    {
        GFG obj = new GFG();
        String s = "SAloni";
        obj.checkPalindrome(s);

    }
}*/
/*public class GFG{
    public void rev(String s)
    {
        StringBuilder sb = new StringBuilder(s);
          
        System.out.println("Reverse String is:"+sb.reverse());
        
    }
    public static void main(String args[])
    {
        GFG obj = new GFG();
        String s = "Saloni";
        System.out.println("String Before Reverse :"+s);
        obj.rev(s);

    }
}*/
/*public class GFG{
    pubic void rev(String s)
    {
        for(int i = 0; i< s.length(); i++)
        {
            
        }
    }
}*/
public class GFG{
    public static String removeZero(String str)
    {
        int i = 0; 
        while(i < str.length() && str.charAt(i) == 0)
        {
            i++;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.replace(0, i," ");
        return sb.toString();
    }
    public static void main(String args[])
    {
        String str = "00000123569";
    str= removeZero(str);
        System.out.println(str);

    }
}


 
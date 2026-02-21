package Java.cts;
import java.util.*;
public class stranagram {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s1="helo";
        String s2="ole";

        System.out.print(findanagram(s1,s2));
    
    }

    public static boolean findanagram(String s1,String s2){
    
    s1=s1.replaceAll("\\s","").toLowerCase();
    s2=s2.replaceAll("\\s","").toLowerCase();
   
    if(s1.length()!=s2.length()) return false;

    char[] arr=s1.toCharArray();
    char[] arr2=s2.toCharArray();

    Arrays.sort(arr);
    Arrays.sort(arr2);
    
   return Arrays.equals(arr,arr2);

    }
    
}

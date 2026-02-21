package Java.cts;
import java.util.*;
public class palindromestr {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = "A man, a plan, a canal: Panama";
        System.out.println(findpalindrome(line));
    
    }

    public static boolean findpalindrome(String line){

        String sen = line.replaceAll("[^a-zA-Z]", "").toLowerCase();
        int left=0;
        int right=sen.length()-1;

        while(left<right){
            if(sen.charAt(left)!=sen.charAt(right)){

                 return false;
            }
            left++;
            right--;
           
        }
         return true;

    }
    
}

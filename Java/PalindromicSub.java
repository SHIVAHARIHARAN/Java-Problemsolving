package Java;
import java.util.*;

public class PalindromicSub {

    public static boolean ispalindrome(String s){

        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right))return false;
                
                left++;
                right--;
        }
        return true;
    }

    public static int countplaindrome(String s){

    int count =0;
    for(int i=0;i<s.length();i++){
        for(int j=i+1;j<=s.length();j++){
            String sub=s.substring(i, j);
            if(ispalindrome(sub)){
                System.out.println("Palindeme:"+sub);
                count++;
            }
        }
    }
    return count;
    }
    public static void main(String[] args) {
        

        Scanner input = new Scanner(System.in);
        String s=input.nextLine();
        int result=countplaindrome(s);
        System.out.println(result);

    }
    
}

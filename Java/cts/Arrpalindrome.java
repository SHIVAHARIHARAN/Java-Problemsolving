package Java.cts;
import java.util.*;
public class Arrpalindrome {
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr = new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        System.out.println(ispalindrome(arr));
    }

    public static boolean palindrome(int num){

        int original=num;
        int rev=0;
         
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num/=10;
        }
        return original==rev;

    }
    public static boolean ispalindrome(int[] arr){
        for(int num : arr){
            if(!palindrome(num)){
                return false;
            }
        }
        return true;
    }

}

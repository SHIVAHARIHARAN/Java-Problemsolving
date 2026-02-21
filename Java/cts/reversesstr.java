package Java.cts;
import java.util.Scanner;
public class reversesstr {

    public static String revstr(String str){
        char[] arr= str.toCharArray();
        int left=0;
        int right=arr.length-1;
        while(left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        return new String(arr);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str= input.nextLine();
        System.out.println(revstr(str));
    }
}

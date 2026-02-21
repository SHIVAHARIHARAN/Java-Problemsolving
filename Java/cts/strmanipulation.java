package Java.cts;
import java.util.*;
public class strmanipulation {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line=input.nextLine();
        char[] arr=line.toCharArray();
        // StringBuilder sb = new StringBuilder(line);
        // sb.reverse();
        // System.out.println(sb);
        int left=0; 
        int right=line.length()-1;
        while(left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        System.out.println(new String(arr));

    }
    
}

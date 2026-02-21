package Java.cts;
import java.util.*;
public class replacevow {
    
    public static void main(String[] args) {
        String word="hello";
       word= word.toLowerCase();
       char[] arr=word.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='a' || arr[i]=='e' || arr[i]=='i' || arr[i]=='o' || arr[i]=='u'){
                arr[i]=(char)(arr[i]+1);
            }   
        }
        System.out.println(new String(arr));
    }
}

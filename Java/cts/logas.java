package Java.cts;
import java.util.*;
public class logas {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr= new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        findcount(arr);
    }
    public static void findcount(int[] arr){
        int count =0;

        for(int i=0;i+2<arr.length;i++){
            
                if(arr[i]+arr[i+2]==arr[i+1]){
                    count++;
                }           
            
            
        }

        System.out.println(count);
    }
    
}

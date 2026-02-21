package Java.cts;
import java.util.*;
public class sensor {
    
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();  
        
        }
        finddrops(arr);
    }
    public static void finddrops(int[] arr){
        int drops=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                drops++;
            }
        }
        System.out.println(drops);
    }
}

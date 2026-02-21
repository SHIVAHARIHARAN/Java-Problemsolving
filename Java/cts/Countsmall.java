package Java.cts;
import java.util.*;
public class Countsmall {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr= new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int[] res=findcount(arr);
        System.out.print(Arrays.toString(res));
    }
    public static int[] findcount(int[] arr){
        int n=arr.length;
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=i+1;j<n;j++){
                if(arr[i]>arr[j]){
                    count++;  
                }
            }
            res[i]=count;
        }
        return res; 
    } 
}

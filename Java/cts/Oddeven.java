package Java.cts;
import java.util.*;
public class Oddeven {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr=new int[parts.length];
        for(int i=0;i<arr.length;i++){

            arr[i]=Integer.parseInt(parts[i]);
        }
        arrange(arr);
    }
    public static void arrange(int[] arr){
        // int l=0;
        // int r=arr.length-1;
        // while(l<r){
        //     int temp=arr[l];
        //     arr[l]=arr[r];
        //     arr[r]=temp;
        //     l++;
        //     r--;
        // }
        // System.out.println(Arrays.toString(arr));
        String res="";
        for(int i=arr.length-1;i>=0;i--){
        
            if(i%2==0){
                res+=arr[i];
            }
        }
        for(int j=1;j<arr.length;j+=2){
            res+=arr[j];
        }

        String[] arrres=res.split("");
        for(String s:arrres){
            System.out.print(s+" ");
        }

    }
    
}

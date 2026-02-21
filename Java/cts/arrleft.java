package Java.cts;
import java.util.*;
public class arrleft {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr = new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int k=input.nextInt();
        leftrotate(arr,k);
        System.out.println(Arrays.toString(arr));
    }
    public static void leftrotate(int[] arr,int k){

        int n=arr.length;
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);

    }
    public static void reverse(int[] arr,int l,int r){
        while(l<r){
            int temp=arr[l];
            arr[l]=arr[r];
        arr[r]=temp;
            l++;
            r--;
    }
    }
    
}

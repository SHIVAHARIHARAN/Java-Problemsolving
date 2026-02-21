package Java.dlt;
import java.util.*;
public class rem {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        System.out.println(remove(n,arr));

    }
    public static int remove(int n,int[] arr){

        int count=0;
        int temp=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]<temp){
                temp=arr[i];
                count++;
            }

        }
        return count;

    }
    
}

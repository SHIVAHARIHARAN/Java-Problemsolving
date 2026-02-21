package Java.cts;
import java.util.*;
public class Thres {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        int c=input.nextInt();

        int[] res=computesum(arr,c);

        System.out.println(Arrays.toString(res));
    }

    public static int[] computesum(int[] arr , int c)
    {
        int n=arr.length;
        int[] result = new int[n];

        int totalsum=0;
        for(int val:arr){
            totalsum+=val;
        }

        for(int i=0;i<n;i++){
            int impact=totalsum-arr[i];

            if(impact>c){
                impact=c;
            }
            result[i]=impact;
        }
          return result;

    }    
}

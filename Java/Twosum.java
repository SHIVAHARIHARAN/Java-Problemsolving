package Java;
import java.util.*;

public class Twosum{
    public  static int[] twosum(int[] arr,int target){

        int count=0;

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                
    

                count=arr[i]+arr[j];
                if(count==target){
                    
                    return new int[]{i,j};
                }


            }
        }

       

    }



    




public static void main(String[] args){
    int[] arr={1,2,3,4,};
    int target=6;
    int[] result = twosum(arr, target);

    System.out.println(Arrays.toString(result));
}
}



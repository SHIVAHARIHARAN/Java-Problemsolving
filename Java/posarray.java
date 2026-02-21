package Java;
import java.util.*;
public class posarray {
    public static void main(String[] args) {
       int[] arr={ 100, 2, 70, 12, 90 };
       int[] dup=arr.clone();
       Arrays.sort(dup);
       for(int i=0;i<arr.length;i++){
        for(int j=0;j<dup.length;j++)
        {
            if(arr[i]==dup[j]){
                System.out.println(j+1);
            }
        }
       }

    }
    
}

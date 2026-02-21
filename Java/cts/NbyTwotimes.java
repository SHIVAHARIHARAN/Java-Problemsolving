package Java.cts;
import java.util.*;
public class NbyTwotimes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
      }
      findelements(arr,n);
    }
    public static void findelements(int[] arr,int n){
        LinkedHashMap<Integer , Integer> map = new LinkedHashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num, 0)+1);
        }

        for(Map.Entry<Integer , Integer> entry:map.entrySet()){
            if(entry.getValue()>n/2)
            System.out.println(entry.getKey());
            return;
            
        }
    }
    
}

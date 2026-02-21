package Java.cts;
import java.util.*;

import Java.ArrayLIst;
public class alternate {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();  
        
        }
        printalternate(arr);

    }
    public static void printalternate(int[] arr){
        Arrays.sort(arr);
        ArrayList<Integer> list = new ArrayList<>();
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            list.add(arr[left]);
            left++;
            if(left<=right){
                list.add(arr[right]);
                right--;
            }
        }
        for(int n:list){
            System.out.print(n+" ");
        }
    }
}

package Java.cts.Twopointers;
import java.util.*;
public class Twosum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] line=input.nextLine().split(" ");
        int[] arr=new int[line.length];
        for(int i=0;i<arr.length;i++){
            arr[i]=Integer.parseInt(line[i]);
        }
        int target=input.nextInt();

        System.out.println(findtwosum(arr,target));
    }
    public static boolean findtwosum(int[] arr,int target){

        int left=0, right=arr.length-1;
        while(left<right){
            if((arr[left]+arr[right])==target){
                return true;
            }
            else{
                right--;
                left++;
            }
            
        }
        
        return false;
    }
    
}

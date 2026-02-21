package Java.cts;
import java.util.*;
public class findindex {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr= new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int find = input.nextInt();
        findindex(arr,find);
    }
    public static void findindex(int[] arr, int num){
        
        if(arr==null){
            System.out.println(-1);
            return;
        }
        int len=arr.length;
        int i=0;

        while(i<len){
            if(arr[i]==num){
                System.out.println(i);
                return;
            }
            else{
                i++;
            }
            
        }
        System.out.println(-1);
        
    }
    
}


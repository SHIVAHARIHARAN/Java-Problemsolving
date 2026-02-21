package Java.cts;
import java.util.*;
public class lctest {

    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    String line = input.nextLine();
    String[] parts=line.split(" ");
    int[] arr=new int[parts.length];
    for(int i=0;i<parts.length;i++){
        arr[i]=Integer.parseInt(parts[i]);
    }
        
    int k = input.nextInt();
    System.out.println(findresult(arr,k));        
    
}

    public static boolean findresult(int[] arr,int k){

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j] && Math.abs(i-j)<=k){
                    return true;
                    
                }
            }
        }
        return false;
    }
   
}

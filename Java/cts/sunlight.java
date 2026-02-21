package Java.cts;
import java.util.*;
public class sunlight {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts = line.split(" ");
        int[] arr= new int[parts.length];
        for(int i=0;i<parts.length;i++)
         {
            arr[i]=Integer.parseInt(parts[i]);
         }

        System.err.println(buildings(arr));
    }

    public static int buildings(int[] arr){
        if(arr.length==0) return 0;

        int count=1;

        for(int i=1;i<arr.length;i++){
            if(!(arr[i]<arr[i-1])){

                count++;
            }
        }

        return count;

    }
    
}


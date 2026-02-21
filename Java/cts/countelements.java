package Java.cts;
import java.util.*;

public class countelements {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line1 = input.nextLine();
        String[] parts1=line1.split(" ");
        int[] arr1= new int[parts1.length];
        for(int i=0;i<parts1.length;i++){
            arr1[i]=Integer.parseInt(parts1[i]);
        }
        String line2 = input.nextLine();
        String[] parts2=line2.split(" ");
        int[] arr2= new int[parts2.length];
        for(int i=0;i<parts2.length;i++){
            arr2[i]=Integer.parseInt(parts2[i]);
        }

        findcount(arr1,arr2);
    
}

    public static void findcount(int[] arr1,int[]arr2){

        int[] res=new int[arr1.length];
        for(int i=0;i<arr1.length;i++){
            int count=0;
            for(int j=0;j<arr2.length;j++){
                if(arr2[j]<=arr1[i]){
                    count++;
                }
            }
            res[i]=count;
        }

        System.out.print(Arrays.toString(res));
    }
}

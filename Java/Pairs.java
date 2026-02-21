package Java;
import java.util.*;

public class Pairs {

    public static void pairs(int[] arr,int target){

        Arrays.sort(arr);
        System.out.println("Array sorted");
        System.out.println(Arrays.toString(arr));
                boolean found=false;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){

                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+" "+arr[j]);
                    found=true;
                }



            }
        }

        if(!found){
             System.out.println("-1");
        }

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n=input.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();

        }
        int target=input.nextInt();

        pairs(arr,target);
    
    }
    
}

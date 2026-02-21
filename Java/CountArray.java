package Java;
import java.util.*;
public class CountArray {
    

    public static void  countarray(int[] arr){

        int oddcount=0;
        int evencount=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                evencount++;
            }
            else{
                oddcount++;
            }
        }

        System.out.println("Even Count :"+evencount);
        System.out.println("Odd Count :"+oddcount);
        


    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();

        int[] arr=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();

        }
        
        countarray(arr);
        
    }
}

package Java.Sorting;
import java.util.*;
public class SelectionSorting{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    int n=input.nextInt();
    
    int[] arr=new int[n];
    for(int i=0;i<arr.length;i++){
      arr[i]=input.nextInt();
      
    }
    
    for(int i=0;i<arr.length-1;i++){
      int minindex=i;
      
      for(int j=i+1;j<arr.length;j++){
        
         if(arr[j]<arr[minindex]){
           minindex=j;
         }
         
      }
      
      if(minindex!=i){
        int temp=arr[i];
        arr[i]=arr[minindex];
        arr[minindex]=temp;
      }
    }
    
    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]);
      if(i!=arr.length-1){
        System.out.print(" ");
      }
    }
  }
}
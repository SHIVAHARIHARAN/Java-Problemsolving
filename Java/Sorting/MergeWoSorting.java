package Java.Sorting;
import java.util.*;
public class MergeWoSorting {
    public static void msort(int[] arr1,int[] arr2){
        int x=arr1.length;
        int y=arr2.length;
       int  i=0,j=0;
       List<Integer> merged =new ArrayList<>();
        while(i<x && j<y){
            if(arr1[i]<=arr2[j]){
                merged.add(arr1[i]);
                i++;
            }
            else{
                merged.add(arr2[j]);
                j++;
            }
        }

        while(i<x){
            merged.add(arr1[i]);
            i++;
        }
        while(j<y){
            merged.add(arr2[j]);
            j++;
        }
        int[] mergedArray = merged.stream().mapToInt(Integer::intValue).toArray();
        System.out.println(Arrays.toString(mergedArray));
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int[] arr1=new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=input.nextInt();
        }
        int m=input.nextInt();
        int[] arr2=new int[m];
        for(int i=0;i<m;i++){
            arr2[i]=input.nextInt();
        }
        msort(arr1,arr2);
    }
}

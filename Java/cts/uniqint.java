package Java.cts;
import java.util.*;
public class uniqint {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr=new int[parts.length];
        for(int i=0;i<arr.length;i++){

            arr[i]=Integer.parseInt(parts[i]);        }
        findseq(arr);
    }
    public static void findseq(int[] arr)
    {
        HashSet<Integer> set = new HashSet<>();
        for(int n:arr){
            set.add(n);
        }
        
        ArrayList<Integer> list = new ArrayList<>(set);
        Collections.sort(list);
        // for(int n:list){
        //     System.out.print(n+" ");
        // }
        System.out.println(list);
    }
    
}

package Java.cts;
import java.nio.channels.Pipe.SourceChannel;
import java.util.*;
public class duparray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        
        int[] res=removedup(arr);
        System.out.println(res.length);
        System.out.println(Arrays.toString(res));

           
    }
    public static int[] removedup(int[] arr){

        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for(int n:arr){
            set.add(n);
        }

        int[] res=new int[set.size()];
        int i=0;
        for(int n:set){
            res[i++]=n;
            
        }
        return res;
    }
}

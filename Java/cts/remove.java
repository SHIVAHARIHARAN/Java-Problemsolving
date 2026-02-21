package Java.cts;
import java.lang.reflect.Array;
import java.util.*;
public class remove {
    
    public static void main(String[] args) {
        int[] n={1,2,3,4,5,1,2,4,5};

        // LinkedHashSet<Integer> set = new LinkedHashSet<>();
        // for(int num:n){
        //     set.add(num);
        // }
        // System.out.println(set);

        ArrayList<Integer> arr= new ArrayList<>();
        for(int i=0;i<n.length;i++){
            if(!arr.contains(n[i])){
                arr.add(n[i]);
            }
        }
        System.out.println(arr);
    }

}

package Java;
import java.util.*;
public class freqofel {

    public static void main(String[] args) {
        int[] arr={1,2,3,1,2,4,4,4,5,6};

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
            map.put(arr[i],map.get(arr[i])+1);
        }
        else{
            map.put(arr[i],1);
        }
        
    }

    List<Map.Entry<Integer,Integer> > set = new ArrayList<>(map.entrySet());
    for(Map.Entry<Integer,Integer> entry:set){
        if(entry.getValue()==1){
            System.out.println(entry.getKey()+" ");
        }
    
    }
    
}

}

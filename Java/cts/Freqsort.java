package Java.cts;
import java.util.*;
public class Freqsort { 
         public static void main(String[] args)
    {
            Scanner input = new Scanner(System.in);
            String line = input.nextLine();
            String[] parts=line.split(" ");
            int[] arr= new int[parts.length];

        for(int i=0;i<parts.length;i++)
        {
            arr[i]=Integer.parseInt(parts[i]);
        }
                Integer[] res=findfreq(arr);
        System.out.print(Arrays.toString(res));
    }

    public static Integer[] findfreq(int[] arr){
        Map<Integer , Integer> freq = new HashMap<>();
        for(int n:arr){
            freq.put(n,freq.getOrDefault(n,0)+1);
        }

        Integer[] boxedarr=Arrays.stream(arr).boxed().toArray(Integer[]::new);
         Arrays.sort(boxedarr, (a, b) -> {
            if (freq.get(a) != freq.get(b)) {
                return freq.get(b) - freq.get(a); 
            }
            return a - b; 
        });
        return boxedarr;
    }
}

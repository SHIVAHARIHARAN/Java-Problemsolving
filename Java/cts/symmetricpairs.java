package Java.cts;
import java.nio.channels.Pipe.SourceChannel;
import java.util.*;
public class symmetricpairs {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        List<int[]> list = new ArrayList<>();
        while(true){
            String line=input.nextLine().trim();
            if(line.equals("")) break;
            String[] parts=line.split(" ");
            int a=Integer.parseInt(parts[0]);
            int b=Integer.parseInt(parts[1]);
            list.add(new int[]{a,b});

        }

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int[] p:list){
            int a=p[0];
            int b=p[1];

            if(map.containsKey(b) && map.get(b)==a){
                System.out.println(a+" "+b);
            }
            else{
                map.put(a,b);
            }
        
            
        }

    }
    
}

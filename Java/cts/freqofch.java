package Java.cts;
import java.util.*;
public class freqofch {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line=input.nextLine().replaceAll("[^A-Za-z]","");
        char[] arr= line.toCharArray();
        HashMap<Character ,Integer> map = new HashMap<>();
        for(char ch:arr){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> entry:map.entrySet())
        {
            System.out.println(entry.getKey()+":"+entry.getValue());
        }
    }
    
}

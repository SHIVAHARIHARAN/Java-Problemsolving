package Java.cts;
import java.util.*;
public class ocuurence {
    

    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        String word="AAxcd";

        findoccurences(word);
    }
    public static void findoccurences(String word)
    {   
        
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
        for(char c:word.toCharArray()){

            map.put(c,map.getOrDefault(c,0)+1);

        }

        // for(Map.Entry<Character,Integer> entry:map.entrySet())
        // {
        //     System.out.println(entry.getKey()+":"+entry.getValue());
        // }

        for(char c:map.keySet()){
            if(map.get(c)==1){

                System.out.println(c);
                break;
            }
        }


    
    }
}

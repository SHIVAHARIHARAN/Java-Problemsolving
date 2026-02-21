package Java.cts;
import java.util.*;
public class firstnonrepeat {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String word=input.nextLine();
        findnon(word);
    }
    public static void findnon(String word){


        LinkedHashMap<Character,Integer> set = new LinkedHashMap<>();
        for(char ch:word.toCharArray()){
            set.put(ch,set.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> entry :set.entrySet()){
            if(entry.getValue()==1){
                System.out.println(entry.getKey());
                break;
            }
        }
    }
    
}

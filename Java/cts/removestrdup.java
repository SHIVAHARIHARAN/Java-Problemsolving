package Java.cts;
import java.util.*;
public class removestrdup {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        String line=input.nextLine().replaceAll("[0-9]", "");
        char[] chr=line.toCharArray();
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        for(char ch:chr){
            set.add(ch);
        }
        StringBuilder sb= new StringBuilder();
        for(char ch:set){
            sb.append(ch);
        }
        System.out.println(sb.toString());
    }
    
}

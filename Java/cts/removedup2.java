package Java.cts;
import java.util.*;
public class removedup2 {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        String line = input.nextLine();
        System.out.println(removedup(line));
    }
    public static String removedup(String line){
        LinkedHashSet<Character> seen=new LinkedHashSet<>();
        StringBuilder sb= new StringBuilder();
        for(char ch:line.toCharArray()){
            char lower = Character.toLowerCase(ch);
            if(!seen.contains(lower)){
                seen.add(lower);
                sb.append(ch);

            }
        }
        return sb.toString();
    }
    
}

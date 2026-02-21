package Java.cts;
import java.util.*;
public class adjrem {
    

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line=input.nextLine();
        remove(line);


    }
    public static void remove(String line){
        StringBuilder sb= new StringBuilder();
        for(char ch:line.toCharArray()){
            if(sb.length()>0 && sb.charAt(sb.length()-1)==ch){
                sb.deleteCharAt(sb.length()-1);
            }
            else{
                sb.append(ch);
            }
        }
        System.out.println(sb.toString());
    }
}

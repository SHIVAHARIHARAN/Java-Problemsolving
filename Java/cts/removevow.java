package Java.cts;
import java.util.*;
public class removevow {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        StringBuilder sb=new StringBuilder(line);
    
        
        for(int i=0;i<sb.length();i++){

            char ch=sb.charAt(i);
            if(Character.toLowerCase(ch)=='a' || Character.toLowerCase(ch)=='e' || Character.toLowerCase(ch)=='i' || Character.toLowerCase(ch)=='o' || Character.toLowerCase(ch)=='u'){
                sb.deleteCharAt(i);
                i--;
            }
        }
        
        System.out.println(sb);
        
    }
    
}

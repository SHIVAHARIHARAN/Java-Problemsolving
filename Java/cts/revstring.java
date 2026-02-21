package Java.cts;
import java.util.*;
public class revstring {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line=input.nextLine();
        StringBuilder sb=new StringBuilder(line);
        sb=sb.reverse();
        System.out.println(sb);
    }
    
}

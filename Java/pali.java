package Java;
import java.util.*;
public class pali {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine().replaceAll("[^a-zA-z0-9]","").toLowerCase();
        StringBuilder sb= new StringBuilder(line);
        sb.reverse();
        if(line.equals(sb.toString())){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not");
        }

    }
}

package Java.cts;
import java.util.*;
public class strpal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line= input.nextLine().replaceAll("[^A-Za-z]","").toLowerCase();
        StringBuilder sb= new StringBuilder(line);
        String rev=sb.reverse().toString();
        if(line.equals(rev)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
        
    }
}

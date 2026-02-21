package Java;
import java.util.*;

public class Substring{

    public static void substr(String s){

        int count=0;

        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=s.length();j++){
                System.out.println(s.substring(i, j));
                count++;
                
            }
        }
        
System.out.println("Total substrings: " + count);

    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s=input.nextLine();
        substr(s);
       
        
    
    }
}

package Java.cts;
import java.util.*;
public class removestr2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();

        String res=line.replaceAll("[AEIOUaeiou]","");
        System.out.println(res);

        // for(int i=0;i<line.length();i++){
        //     char ch = line.charAt(i);
        //     if (Character.toLowerCase(ch) != 'a' &&
        //         Character.toLowerCase(ch) != 'e' &&
        //         Character.toLowerCase(ch)!= 'i' &&
        //         Character.toLowerCase(ch) != 'o' &&
        //         Character.toLowerCase(ch) != 'u'){

        //         res+=ch;


        //         }
        
        // }
        // System.out.println(res);
    }
    
}

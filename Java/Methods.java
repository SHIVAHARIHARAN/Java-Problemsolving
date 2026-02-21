package Java;
import java.util.Scanner;


public class Methods {
    
        public static void greetuser(String user){
            System.out.println("hello" +user);

        
        }

        public static void main(String[] args) {

            Scanner input=new Scanner(System.in);
            System.out.println("enter your name");
            String user=input.nextLine();
            greetuser(user);
        
    }
    

}
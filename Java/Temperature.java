package Java;
import java.util.Scanner;

public class Temperature {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("enter the temp :");
        int temp=input.nextInt();

        if(temp<18){
            System.out.println("Heater turned ON");
        }
        else if (temp>26) {

            System.out.println("AC turned ON");

            
        } else {
            System.out.println("nothing happens");

            
        }
        
    }
    
}

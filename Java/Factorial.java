package Java;
import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        
    System.out.print("enter the number : ");
    Scanner input = new Scanner(System.in);
    int number=input.nextInt();
    int result=1;
    if(number<0){
        System.out.println("Invalid input");
    }
    else{
        while(number>0){

            result*=number;
            number--;
        }
        System.out.println("Factorial is : " + result);
    
    }

    }
    
}

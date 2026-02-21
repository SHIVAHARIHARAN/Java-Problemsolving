package Java;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Exception{

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        try{
        System.out.print("Enter the Numerator : ");
        int num=input.nextInt();



        System.out.print("Enter the Denominator: ");
        int den=input.nextInt();

        int result=num/den;
         System.out.print("Result  "+result);
          System.out.println("Division successful");

        
            
        }catch(ArithmeticException e){

            System.out.println("Cannot divide by Zero");

        }
catch(InputMismatchException e){
    
    System.out.println("Enter valid input!! only Numbers");



}
finally{

    System.out.println("Program Executed");
    input.close();

}
        
    
    }
}
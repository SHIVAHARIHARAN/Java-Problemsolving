package Java;
import java.util.Scanner;

public class Method {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter thr NUmber:");
        int x=input.nextInt();
        evenodd(x);
        input.close();
        
    }

    public static void evenodd(int x){

        if(x%2==0){

            System.out.println("The number " +x+ " is even");
        }

        else{
            System.out.println("The number " +x+ " is odd");

        }
    }
    
}

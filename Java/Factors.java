package Java;
import java.util.Scanner;

public class Factors{
    
public static void main(String[] args) {
    Factorscheck();  // No arguments passed
}



public static void Factorscheck() {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter number: ");
    int num = input.nextInt();

    System.out.println("The factors of " + num + " are:");
    for (int i = 1; i <= num; i++) {
        if (num % i == 0) {
            System.out.println(i);
        }
    }
    input.close();
}

}
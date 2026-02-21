package Java;

import java.util.Scanner;

public class ReverseNum{
    public static void main(String[] args) {
        System.out.println("Enter the Number :");
        Scanner input = new Scanner(System.in);
        int number=input.nextInt();
        int reversed=0;
        while(number!=0){
            int digit=number%10;
            reversed=reversed*10+digit;
            number = number/10;

        }
        System.out.println("Reversed Number is " +reversed);
    input.close();

    }
    

}

package Java;
import java.util.Scanner;

public class PalindromeNum {
    public static void main(String[] args) {
        System.out.print("Enter the number");
        Scanner input = new Scanner(System.in);
        int num=input.nextInt();
        int originalnum=num;
        int reversed=0;
        while(num!=0){
            int digit=num%10;
            reversed=reversed*10+digit;
            num=num/10;
          
        }
        if(reversed==originalnum)
        {
        System.out.println("the nnumber is palidromwe");
        }
        else{
            System.out.println("the nnumber is not palidromwe");
        }
        
 input.close();
    }
    
}

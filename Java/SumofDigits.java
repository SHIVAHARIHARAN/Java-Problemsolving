package Java;
import java.util.Scanner;
public class SumofDigits {

    public static void main(String[] args) {
        System.out.print("Enter the number : ");
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int sum=0;
        while(num!=0){
            int digit=num%10;
            sum+=digit;
            num=num/10;

        }
        System.out.print(sum);
        input.close();
    }    
    
}

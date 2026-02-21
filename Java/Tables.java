package Java;
import java.util.Scanner;

public class Tables {
    public static void main(String[] args) {
        System.out.print("Enter the number : ");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int i=1;
        while(i<=10){
            int result=number*i;
            System.out.println(number + "X" + i + "=" + result );
            i++;
            
            }
        }
      
    }


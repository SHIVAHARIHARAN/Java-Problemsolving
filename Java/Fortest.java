package Java;

import java.util.Scanner;

public class Fortest {
    public static void main(String[] args) {
        System.out.print("Enter the number : ");
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int reversed=0;
      for(;num!=0;num/=10){
        int digit=num%10;
        reversed=reversed*10+digit;

      }
      System.out.println("Reversed number: " + reversed);
        
    }
    
}

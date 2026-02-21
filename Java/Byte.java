package Java;
import java.util.*;
import java.util.Scanner;
public class Byte {
    public static void main(String[] args) {
      System.out.print("Enter Base pay");
      Scanner input = new Scanner(System.in);
      
      int Basepay=input.nextInt();
      
      System.out.print("Enter Bonus pay");
      
      int Bonuspay=input.nextInt();
      
      System.out.print("Enter Otherpay");
      
      int Others=input.nextInt();
      
      int Totalpay=Basepay+Bonuspay+Others;
      
      System.out.println((float)Totalpay);
      
      
      
      
  }
}
package Java.EY;
import java.util.*;
import java.util.concurrent.Flow.Subscriber;


public class Numpattern {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
 for (int i = 0; i < n; i++) { // rows
            int num = n; // start at 4 every row
            for (int j = 0; j < n; j++) { // columns
                System.out.print(num);
                if (j >= n - i - 1) { 
                    // start decreasing only in last (i+1) columns
                    num--;
                }
            }
            System.out.println();
        }
    }


    
}

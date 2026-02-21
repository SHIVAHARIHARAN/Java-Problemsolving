package Java;
import java.util.*;
public class fib {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();

        int a=0, b=1;
        for(int i=1;i<=n;i++){
            System.out.println(a+" ");
            int next=a+b;
            a=b;
            b=next;
        }

    }
    
}

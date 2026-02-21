package Java.cts;
import java.util.*;
public class fib {

    public static void main(String[] args) {
   
        int n=8;
        int a=0;
        int b=1;
        System.out.println(a+" "+b);
        for(int i=2;i<=n;i++){
            int c=a+b;
            System.out.println(c+" ");
            a=b;
            b=c;

            
        }
    }

    
}

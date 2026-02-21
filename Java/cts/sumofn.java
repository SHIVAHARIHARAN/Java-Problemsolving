package Java.cts;
import java.util.*;
public class sumofn {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        findsum(n);
    }
    public static void findsum(int n){
        int sum=n*(n+1)/2;
        
        System.out.println(sum);
    }

}

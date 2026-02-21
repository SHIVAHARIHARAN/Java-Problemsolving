package Java;
import java.util.*;
public class sumofD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        System.out.println(sum(n));

    }
    public static int sum(int n){
        int sum=0;
        while(n!=0){
            int d=n%10;
            sum+=d;
            n=n/10;
        }
        return sum;
    }
}

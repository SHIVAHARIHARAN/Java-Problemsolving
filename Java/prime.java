package Java;
import java.util.*;
public class prime {

    public static boolean primecheck(int n){
        
        if(n<=1){
            return false;
        }
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                return false;
            }
        }

        return true;

    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        System.out.println(primecheck(n));
    }
}

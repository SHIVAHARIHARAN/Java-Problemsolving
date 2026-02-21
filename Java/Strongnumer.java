package Java;
import java.util.*;
public class Strongnumer {

    public static int fact(int n){
        int fact=1;
        if(n==0) return 1;

        else{
            for(int i=1;i<=n;i++){
                fact=fact*i;
            }
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();

        int num=n;
        int sum=0;
        while(n!=0){
            int d=n%10;
            sum+=fact(d);
            n=n/10;

        }
        if(sum==num){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
}

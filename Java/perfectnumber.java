package Java;
import java.util.*;
public class perfectnumber {

    public static boolean squareroot(int n){
        if(n>=0){
            int num=(int)Math.sqrt(n);

            return ((num*num)==n);
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        if(squareroot(n)){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}

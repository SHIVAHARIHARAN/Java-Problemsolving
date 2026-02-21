package Java;
import java.util.*;
public class revd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        System.out.println(rev(n));
    }
    public static int rev(int n){
        String res="";
        while(n!=0){
            int d=n%10;
            res+=d;
            n=n/10;
        }

        return Integer.valueOf(res);
    }

}

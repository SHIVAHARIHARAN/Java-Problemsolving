package Java.cts;
import java.util.*;
public class Happynumber { 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num=input.nextInt();
        findhappy(num);
    }
    public static void findhappy(int num){

        int result=finddigit(num);
        System.out.println(result);
    }
    public static int finddigit(int num){
        int sum=0;

        while(num>0){
        if(num>10 && num!=1)
        {

            int digit=num%10;
            sum=sum+digit;
            num=num/10;
        }
    }
    if(sum==10 || sum==1){
        return sum;
    }
    return 0;
    }
    
}

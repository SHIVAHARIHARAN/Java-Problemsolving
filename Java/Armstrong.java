package Java;
import java.util.*;
public class Armstrong {

    public static void findarm(int num,int size){
        int sum=0;
        int n=num;
        while(num!=0){
            int d=num%10;
            sum+=Math.pow(d, size);
            num=num/10;
        }
        if(sum==n){
            System.out.println("yes");
        }
        else{
            System.out.println("NO");
        }

    }
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int num=n;
        int size=0;
        while(n!=0){
            n=n/10;
            size=size+1;
        }
        findarm(num,size);
    }
}

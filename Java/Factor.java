package Java;
import java.util.*;
public class Factor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        System.out.println(1+" ");
        for(int i=2;i<=(n/2);i++){
            if(n%i==0){
                System.out.println(i+" ");
            }
        }
       
    }
    
}

package Java;
import java.util.*;
public class HCF {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n1=input.nextInt();
        int n2=input.nextInt();
        System.out.println(find(n1,n2));

    }
    public static int find(int n1,int n2){
        int hcf=0;

        for(int i=1;i<=n1 || i<=n2;i++){
            if(n1%i==0 && n2%i==0) 
            {
                hcf=i;
            }
            
        }
        return hcf;
    }
    
}

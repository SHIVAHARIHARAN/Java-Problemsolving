package Java;

import java.util.Scanner;

public class primeranje {

    public static boolean primecheck(int n){

        if(n<2){
            return false;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;

    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n1=input.nextInt();
        int n2=input.nextInt();

        for(int i=n1;i<=n2;i++){
            if(primecheck(i)){
                System.out.println(i);
            }
        }
    }
}

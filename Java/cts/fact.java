package Java.cts;

public class fact {
    public static void main(String[] args) {
        int n=5;
        System.out.println(findfact(n));
    }
    public static int findfact(int n){
        if(n<=1) return 1;
        
        int fact=1;
            for(int i=2;i<=n;i++){
                    fact=fact*i;
            }
            return fact;
        
    }
}

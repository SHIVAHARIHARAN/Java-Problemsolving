package Java;

public class Divisors {


    public static int finddivisors(int n){
        int sum=0;

        if(n>0){
            
            for(int i =1;i<=n;i++){
                if(n%i==0){
                    sum+=i;   
                }
                
            }           
        }

         return sum;    
    }
    
    public static void main(String[] args){

        System.out.println(finddivisors(12));

    }
    
}

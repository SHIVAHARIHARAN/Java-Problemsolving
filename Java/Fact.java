package Java;

import java.math.BigInteger;

public class Fact {


    public static BigInteger  findfact(int n){
         BigInteger result =BigInteger.ONE;

        if(n>0){
            for(int i=1;i<=n;i++){

                result=result.multiply(BigInteger.valueOf(i));

            }
          
        }
        return result;
    }
    public static void main(String[] args){

        System.out.println(findfact(13));

    }
    
}

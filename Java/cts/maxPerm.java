package Java.cts;
import java.util.*;
public class maxPerm {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line=input.nextLine();
        String[] words=line.split(" ");
        System.out.println(permutation(words));
    }
    public static int permutation(String[] words){

        int maxcount=0;
        for(String word:words){
           String cleanedword= word.replaceAll("[AEIOUaeiou]","");
           int count=factorial(cleanedword.length());

           if(count>maxcount){
            maxcount=count;
           }

        }
        return maxcount;

    }
    public static int factorial(int n){
        if(n<=1) return 1;

        int fact=1;
        for(int i=2;i<=n;i++)
            {
                fact*=i;
            }           
            
        return fact;
    }
}

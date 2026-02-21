package Java;
import java.util.Scanner;

public class SumofN{

    public static void main(String[] args){

        Scanner input=new Scanner(System.in);
        System.out.print("Enther the number  ");
        int n=input.nextInt();
        int i=1;
        int result=0;
        while(i<=n){
            
             result += i;
            i++;


        }
        System.out.println(result);
        input.close();


}
}
package Java.cts;
import java.util.*;
public class Range {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts= line.split(" ");
        ArrayList<Integer> list = new ArrayList<>();
        for(String part:parts){
            list.add(Integer.parseInt(part));
        }
        int n=input.nextInt();
        int m=input.nextInt();

        

        if(!found(list,n,m)){
            System.out.println("No");
        }
        else{
            System.out.println("Yes");
        }
    }

    public static boolean found(ArrayList<Integer> list , int n , int m){

     while(n<=m){
        if(!list.contains(n)){
            return false;
        }
        n++;
     }
      
     return true;


    }
    
}

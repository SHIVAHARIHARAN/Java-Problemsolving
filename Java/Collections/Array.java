package Java.Collections;
import java.util.*;

public class Array
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int n=input.nextInt();

        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(input.nextInt());
        }

        ArrayList<Integer> unique=new ArrayList<>();

        for(int nums : list){
            if(!unique.contains(nums)){
                unique.add(nums);
            }
        }

        System.out.println(unique);
        
    }
    
}

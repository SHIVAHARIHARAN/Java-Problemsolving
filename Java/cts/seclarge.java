package Java.cts;
import java.util.*;
public class seclarge {

    public static void find(List<Integer> list){

        int max=list.get(0);
        int secmax=list.get(0);

        for(int nums:list){
            if(nums>max){
                secmax=max;
                max=nums;

            } 
            else if (nums>secmax && nums!=max){

                secmax=nums;

            }
        }

        if(secmax==max){
            System.out.println("No");
        }
        else{
            System.out.println(secmax);
        }

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] arr=line.split(" ");
        List<Integer> list = new ArrayList<>();
        for(String s:arr){
            list.add(Integer.parseInt(s));
        }
        find(list);

    }
    
}

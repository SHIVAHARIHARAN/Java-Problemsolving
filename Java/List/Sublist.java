package Java.List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sublist {


    public static <T> List<List<T>> partition(List<T> list,int k){

        List<List<T>> result = new ArrayList<>();

        int n=list.size();

        for(int i=0;i<n;i+=k){
          result.add(new ArrayList<>(list.subList(i, Math.min(i + k, n))));
        }

        return result;  


    }
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] nums=line.split(" ");
        List<Integer> list = new ArrayList<>();
        for(String s:nums){
            list.add(Integer.parseInt(s));
        }
        int k = input.nextInt();

        partition(list,k);

        List<List<Integer>> partition = partition(list, k);
        System.out.println(partition);
        
    }
    
}

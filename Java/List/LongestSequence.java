package Java.List;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Scanner;

public class LongestSequence {

    public static void findseq(List<Integer> list){
        
        Set<Integer> set = new HashSet<>(list);
        int max=0;
        for(int nums:set){
            if(!set.contains(nums-1)){
                int current = nums;
                int length=1;

                while(set.contains(current+1)){

                    current++;
                    length++;

                }

                max=Math.max(max,length);

            }


        }
        System.out.println(max);


    }
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] tokens=line.split(" ");
        for(String s:tokens){
            list.add(Integer.parseInt(s)); 
        }

        findseq(list);
        
    }
    
}




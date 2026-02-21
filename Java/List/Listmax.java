package Java.List;
import java.util.*;

import java.util.ArrayList;

public class Listmax {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] tokens=line.split(" ");
        for(String s:tokens){
            list.add(Integer.parseInt(s)); 
        }
        int min=list.get(0);
        int max=list.get(0);

        for(int i=0;i<list.size();i++){
            if(list.get(i)>max){
                max=list.get(i);
            }
            if(list.get(i)<min){
                min=list.get(i);
            }
        }
        System.out.print(min+" ");
        System.out.print(max);

    }
    
}

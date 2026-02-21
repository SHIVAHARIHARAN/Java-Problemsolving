package Java;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class removedplist {
    public static void main(String[] args) {
     List<Integer> list = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] tokens=line.split(" ");
        for(String s:tokens){
            list.add(Integer.parseInt(s)); 
        }
        List<Integer> unqlist = new ArrayList<>();
        for(int i=0;i<list.size();i++){

       if(!unqlist.contains(list.get(i))){
        unqlist.add(list.get(i));
       }
    }
        for(int i=0;i<unqlist.size();i++){
            System.out.print(unqlist.get(i)+" ");
        }
    }
    
}

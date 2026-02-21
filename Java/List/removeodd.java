package Java.List;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Iterator;

public class removeodd {

    public static void removeoddelements(List<Integer> list){

        // List<Integer> evenlist=new ArrayList<>();
        // for(int i:list){
        //     if(i %2==0){
        //         evenlist.add(i);
        //     }
        // }
        // 

        Iterator<Integer> it = list.iterator();
        while(it.hasNext()){
        if(it.next() % 2 != 0){
        it.remove();
        }
}
for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
        

    }
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
          Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] tokens=line.split(" ");
          for(String s:tokens){
            list.add(Integer.parseInt(s)); 
         }

         removeoddelements(list);
        
    }
    
}

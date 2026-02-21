package Java;
import java.lang.reflect.Array;
import java.util.*;
public class ArrayLIst {

    public static void main(String[] args){
      
        HashMap<Integer,String> students=new HashMap<>();
        students.put(146,"shiva");
        students.put(109,"Prajish");
        students.put(142,"Pk");

        System.out.println(students.get(146));
        if(students.containsKey(110)){
            System.out.println("yes");
        }
        else{
            System.out.println("no");

        }

        System.out.println(students.keySet());
        System.out.println(students.entrySet());



       

    }

    }
    


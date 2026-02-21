package Java;
import java.util.*;

public class TodoList {

    public static void main(String[] args) {
        
        LinkedList<String> tasks = new LinkedList<>();

        tasks.add("Grocery");
        tasks.add("Workout");
        tasks.add("Documentaion");
        tasks.add("Yoga");
        tasks.add("Movie");
 
        System.out.println("To Do Tasks :" + tasks);

        tasks.addFirst("Learning");

        System.out.println("New Taskes Added  :" + tasks);


        tasks.remove(3);

    System.out.println("Taskes After Completing :" + tasks);





    }

    
}

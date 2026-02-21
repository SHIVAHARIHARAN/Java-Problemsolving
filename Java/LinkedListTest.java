package Java;
import java.util.*;

public class LinkedListTest {

    public static void main(String[] args) {
        
        LinkedList<String> students = new LinkedList<>();

        students.add("Rithika");
        students.add("Shiva");
        students.add("Pradeep");
        students.add("Prajish");
        students.add("Naveen");

        System.out.println("The Overall Students are :" + students);

        students.addFirst("Ashik");
        students.addLast("Sumalesh");

         System.out.println("The New Students are :" + students);

         students.removeFirst();
         students.removeLast();

          System.out.println("The old Students are :" + students);

    }
    
}

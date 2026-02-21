package Java;
import java.util.*;

public class TreeSetTest {

    public static void main(String[] args) {
        
        TreeSet<String> students = new TreeSet<>();

        students.add("Vishnu");
        students.add("Ram");
        students.add("Rithika");
        students.add("Aakash");
        students.add("Shiva");
        students.add("Aakash");

        System.out.println("The Students are :" + students);
        System.out.println("The no of Students are : " + students.size());



    }
    
}

package Java;
import java.util.*;
public class HashSetTest {
    

    public static void main(String[] args) {
        
        HashSet<String> names = new HashSet<>();

        names.add("Ram");
        names.add("kaniska");
        names.add("sumal");
        names.add("shiva");
        names.add("Ram");
        names.add("sumal");

        System.out.println("vistors : " + names);

        System.out.println("The total visitors are : " + names.size());
    
}
}

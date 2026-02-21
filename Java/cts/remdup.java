package Java.cts;
import java.util.*;
public class remdup {

    public static void main(String[] args) {
        String word="HHelolL";
        System.out.println(removedup(word));
    }
    public static String removedup(String s) {
    String result = "";

    for (int i = 0; i < s.length(); i++) {
        char ch = s.charAt(i);

        if (result.indexOf(ch) == -1) {   // not present yet
            result += ch;
        }
    }

    return result;
}

}

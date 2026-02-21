package Java.cts;
import java.util.*;
public class finddist {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        find(line);

    }
    public static void find(String line){
        int maxcount=0;
        for(int i=0;i<line.length();i++){
            char ch=line.charAt(i);
            int last=line.lastIndexOf(ch);
            int dist=last-i;
            if(dist>maxcount){
                maxcount=dist;
        }
        }
        System.out.println(maxcount);
    }
    
}

package Java.cts;
import java.util.*;
public class Asci {
    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        String line=input.nextLine();
        findvalue(line);

    }
    public static void findvalue(String line){

       char f=line.charAt(0);
       char s=line.charAt(1);
       int diff=(int)s-(int)f;
       int newdif=(int)f+diff;
       char res=(char)newdif;
        
        System.out.print(res);

    }
    
}

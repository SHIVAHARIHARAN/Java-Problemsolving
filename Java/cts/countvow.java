package Java.cts;
import java.util.*;
public class countvow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line=input.nextLine().replaceAll("[0-9]", "");
        String vowels="aeiouAEIOU";
        int vow=0;
        int cons=0;
        for(int i=0;i<line.length();i++){
            char ch=line.charAt(i);
            if(vowels.indexOf(ch)!=-1){
                vow++;
            }
            else if(Character.isLetter(ch))
                cons++;
            }
            System.out.println(cons);
            System.out.println(vow);
        }
        

    }
    


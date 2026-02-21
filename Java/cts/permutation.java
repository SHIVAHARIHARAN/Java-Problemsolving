package Java.cts;
import java.util.*;
public class permutation {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String word="ABC";
        permute(word,"");
    }
    public static void permute(String word,String formed){

        if(word.length()==0){
            System.out.println(formed);
            return;
        }
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);

            String newword=word.substring(0, i)+word.substring(i+1);
        
            permute(newword,formed+ch);
        }

    }
    
}

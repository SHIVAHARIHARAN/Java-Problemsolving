package Java.cts;
import java.util.*;
public class logas1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line=input.nextLine();
        System.out.println(reverse(line));

    }
    public static String reverse(String sen){
        String[] words=sen.trim().split("\\s+");
        for(int i=0;i<words.length;i++){
            char[] letters=words[i].toCharArray();
            int left=0;
            int right=letters.length-1;
            while(left<right){
                char temp=letters[left];
                letters[left]=letters[right];
                letters[right]=temp;
                left++;
                right--;
            }
            words[i]= new String(letters);
        }

        return String.join(" ", words);
        
    }
    
}

package Java.List;
import java.util.*;

public class palindromelist {

    public static boolean ispalindrome(String word){
        int left=0 , right=word.length()-1;
        while(left<right){
            if(word.charAt(left)!=word.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;

    }

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        for(String s:parts){
            list.add(s);
        }

          Iterator<String> words = list.iterator();
          List<String> pallist=new ArrayList<>();

          while(words.hasNext()){
            String word=words.next();
            if(ispalindrome(word)){
                pallist.add(word);

            }
            
          
        }

        System.out.print(pallist);

    }
    
}

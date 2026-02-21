package Java;

public class RevSentence {

    public static String revsen(String sen){

        String[] words=sen.trim().split("\\s+");

        int left=0;
        int right=words.length-1;

        while(left<right){
         String temp=words[left];
         words[left]=words[right];
         words[right]=temp;

         left++;
         right--;

        }

        return String.join(" ", words);

    }
    public static void main(String[] args) {

        String sen ="Hello Java";
        System.out.println(revsen(sen));
        
    }
    
}

package Java.cts;
import java.util.*;
public class removeadj {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        System.out.println(removeadj(line));
    }

    public static String removeadj(String word){


        char[] arr=word.toCharArray();
        Stack<Character> stack = new Stack<>();
        for(char ch:arr){
            if(!stack.isEmpty() && stack.peek()==ch){
                stack.pop();
            }
            else{
                stack.push(ch);
            }
        }


        StringBuilder res=new StringBuilder();
        for(char ch:stack){
            res.append(ch);
        }
        return res.toString();
    }

    
}

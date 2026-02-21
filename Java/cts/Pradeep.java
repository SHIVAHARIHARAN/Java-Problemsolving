package Java.cts;
public class Pradeep {
    
    public static void main(String[] args) {
        String input="1a2b3c4d5";
        int count=0;
        for(int i=1;i<input.length()-1;i++){
            char s=input.charAt(i);
           if(Character.isLetter(s) && 
           Character.isDigit(input.charAt(i-1)) 
           && Character.isDigit(input.charAt(i+1))){
                count++;
            }     

            
        
    }
    System.out.println(count);
}
}

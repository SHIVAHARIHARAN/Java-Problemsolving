package Java;
import java.util.Random;

public class RandomTest{

    public static void main(String[] args) {
        Random random = new Random();
       int randigit1=random.nextInt(0,10);
    System.out.println(randigit1);
       int randigit2=random.nextInt(10,100);
    System.out.println(randigit2);
       int randigit3=random.nextInt(100,1000);
    System.out.println(randigit3);
       int randigit4=random.nextInt(1000,10000);
    System.out.println(randigit4);
        
    }

    
    
}

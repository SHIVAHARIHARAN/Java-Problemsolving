package Java;
import java.util.*;

public class InsertPerformance {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

       list.add(1);
       list.add(20);
       list.add(30);
       list.add(40);

       int left =0;
       int right=list.size()-1;

       while(left<right){
        int temp=list.get(left);
        list.set(left,list.get(right));
        list.set(right,temp);
        left++;
        right--;
       }

    // Scanner input = new Scanner(System.in);
    // String line=input.nextLine();
    // String[] parts=line.split(" ");
    // for(String s: parts){

    //     Scanner sc = new Scanner(s);
    //     if(sc.hasNextInt()){
    //     list.add(sc.nextInt());
    // }
    // else{
    //     sc.next();
    // }
    // }
       for(int i=0;i<list.size();i++){
        System.out.print(list.get(i)+" ");
       }
    }
}

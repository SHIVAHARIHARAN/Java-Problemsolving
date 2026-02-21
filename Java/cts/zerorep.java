package Java.cts;
import java.util.*;
public class zerorep {
    public static void replace(List<Integer> list){
       

        List<Integer> result= new ArrayList<>(list);

        for(int i=0;i<list.size();i++){
            if(list.get(i)==0){
                Integer left=null;
                for(int l=i-1;l>=0;l--){
                    if(list.get(l)!=0){
                        left=list.get(l);
                        break;
                    }
                }

                Integer right=null;
                for(int r=i+1;r<list.size();r++){
                    if(list.get(r)!=0){
                        right=list.get(r);
                        break;
                    }
                }

                // Decision logic
            if (left == null && right == null)
                result.set(i, 0);         // all zeros
            else if (left == null)
                result.set(i, right);     // only right exists
            else if (right == null)
                result.set(i, left);      // only left exists
            else
                result.set(i, Math.max(left, right));

            }
        }
        System.out.println(result);
    }
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        String line = input.nextLine();
        String arr[]=line.split(" ");
        List<Integer> list = new ArrayList<>();
        for(String s:arr){
            list.add(Integer.parseInt(s));
        } 
        replace(list);
    }
}

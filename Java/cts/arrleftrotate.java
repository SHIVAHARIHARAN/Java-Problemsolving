package Java.cts;
import java.util.*;

public class arrleftrotate {
    public static void  reverse(List<Integer> list,int left,int right){
        
        while(left<right){
            int temp=list.get(left);
            list.set(left,list.get(right));
            list.set(right,temp);
            left++;
            right--;
        }
    }
    
    public static void leftrotate(List<Integer> list, int k){

        int n=list.size();
        k=k%n;
        reverse(list,0,k-1);
        reverse(list,k,n-1);
        reverse(list,0,n-1);

    }



    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line=input.nextLine();
        String[] arr=line.split(" ");
        int k=input.nextInt();
        List<Integer> list = new ArrayList<>();
        for(String s:arr){
            list.add(Integer.parseInt(s));
        }
        leftrotate(list,k);
        System.out.println(list);
    }
    
}

package Java.List;
import java.util.*;
public class RotateList{

    public static List<Integer> reverse(List<Integer> list,int left , int right){
    
        while(left<right){
            int temp=list.get(left);
            list.set(left,list.get(right));
            list.set(right,temp);
            left++;
            right--;
        }
        return list;
       
    }


    public static void rotate(List<Integer> list,int k){
     
        int n=list.size();
        k=k%n;
        reverse(list ,0,n-1);
        reverse(list,k,n-1);
        reverse(list,0,k-1);

    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] nums=line.split(" ");
        List<Integer> list = new ArrayList<>();
        for(String s:nums){
            list.add(Integer.parseInt(s));
        }
        int k = input.nextInt();

        rotate(list,k);
        System.out.println(list);

    }

}
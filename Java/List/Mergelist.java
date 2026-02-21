package Java.List;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Mergelist {

    public static void main(String[] args) {
         List<Integer> list1 = new ArrayList<>();

         Scanner input = new Scanner(System.in);
         int n1=input.nextInt();
         for(int i=0;i<n1;i++){
            list1.add(input.nextInt());
         }
         List<Integer> list2 = new ArrayList<>();
         int n2=input.nextInt();
          for(int i=0;i<n2;i++){
            list2.add(input.nextInt());
         }
       List<Integer> merge=new ArrayList<>();
       int i=0,j=0;

       while(i<list1.size() && j<list2.size() ){

        if(list1.get(i)<list2.get(j)){
            merge.add(list1.get(i));
            i++;
        }
        else{
            merge.add(list2.get(j));
            j++;
        }

       }

       while(i<list1.size()){
        merge.add(list1.get(i));
        i++;
       }
       while(j<list2.size()){
        merge.add(list2.get(j));
        j++;
       }

       for(i=0;i<merge.size();i++){
        System.out.print(merge.get(i)+" ");
       }

    }
    
}

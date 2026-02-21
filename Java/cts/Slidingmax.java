package Java.cts;
import java.util.*;
public class Slidingmax {
    public static void main(String[] args) {
        int[] arr={1,3,-1,-3,5,3,6,7};
        int k=3;

        int[] out=findmax(arr,k);
        System.out.println(Arrays.toString(out));
    }
    public static int[] findmax(int[] arr,int k){

         ArrayList<Integer> list = new ArrayList<>();
         Queue<Integer> q= new LinkedList<>();

         int left=0;
         int right=0;
         while(right<arr.length){

            if(arr[right]<0){
                q.add(arr[right]);
            }
            if(right-left+1==k){

                if(q.isEmpty()){
                    q.add(0);
                }
                else
                    list.add(q.peek());

                 if (!q.isEmpty() && q.peek() == arr[left])
                    q.poll();

                left++;
                
            }
            right++;

         }
         int[] res=new int[list.size()];

         for(int i=0;i<list.size();i++){
            res[i]=list.get(i);
         }


         return res;


        };
    }
    


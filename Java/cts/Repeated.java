package Java.cts;
import java.util.*;

import org.xml.sax.HandlerBase;
public class Repeated {

     public static void main(String[] args) 
        {

        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr= new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int n=input.nextInt();
        findrep(arr,n);
        }
        public static void findrep(int[] arr,int n){
            HashSet<Integer> set = new HashSet<>();
            int[] res=new int[2];
            int idx=0;
            for(int num:arr){
                if(set.contains(num)){
                    res[idx++]=num;
                }
                else{
                    set.add(num);
                }
                
            }
            System.out.println(res[0]+" "+res[1]);
        }
}

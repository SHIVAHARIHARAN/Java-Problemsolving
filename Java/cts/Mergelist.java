package Java.cts;
import java.util.*;
public class Mergelist {

    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int[] b={5,6,7,8};
        int[] c= new int[a.length+b.length];
        for(int i=0;i<a.length;i++){
            c[i]=a[i];
        }

        int ind=a.length;
        for(int j=0;j<b.length;j++){
            c[ind]=b[j];
            ind++;
        }
        System.out.println(Arrays.toString(c));

    }
    
}

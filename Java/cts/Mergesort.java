package Java.cts;
import java.util.*;
public class Mergesort {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = input.nextInt();
        }
        int m = input.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) {
            b[i] = input.nextInt();
        }
        int[] res=mergesort(a,b);
        System.out.println(Arrays.toString(res));
    }
    public static int[] mergesort(int[] a,int[] b){
        int n=a.length;
        int m=b.length;
        int[] res=new int[n+m];

        int i=0;
        int j=0;
        int k=0;

        while(i<n&&j<m){
            if(a[i]<=b[j]){
                res[k++]=a[i++];
            }
            else{
                res[k++]=b[j++];
            }
        }
        while(i<n){
            res[k++]=a[i++];
        }
        while(j<m){
            res[k++]=b[j++];
        
        }
        return res;
    }
    
}

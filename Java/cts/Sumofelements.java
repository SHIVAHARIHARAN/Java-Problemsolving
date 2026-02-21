package Java.cts;
import java.util.*;
public class Sumofelements {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] parts=line.split(" ");
        int[] arr= new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int k=input.nextInt();

        System.out.println(minoperations(arr,k));
    }
    public static int minoperations(int[] arr,int k)
    {

        PriorityQueue<Integer> pq= new PriorityQueue<>();
        for(int n:arr) pq.add(n);

        int operations=0;
        while(!pq.isEmpty() && pq.peek()<k){
            int small=pq.poll();
            int secondsmall=pq.poll();

            int sum=small+secondsmall;

            pq.add(sum);
            operations++;
        }
        return operations;
    }
}

package Java.cts;
import java.util.*;
public class skipalternate {
    // public static void main(String[] args) {
    //     Scanner input= new Scanner(System.in);
    //     String line=input.nextLine();
    //     String[] arr=line.split(" ");
    //     for(int i=1;i<arr.length;i+=2){
    //         System.out.print(arr[i]+" ");



    public static void printAlternate(String[] arr, int index) {
       
        if (index >= arr.length) {
            return;
        }

        System.out.print(arr[index] + " ");

        printAlternate(arr, index + 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] arr = line.split(" ");

        
        printAlternate(arr, 0);
    }
}

    


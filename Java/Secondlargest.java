package Java;
import java.util.Scanner;

public class Secondlargest{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n=input.nextInt();

        int[] arr=new int[n];

        for(int i=0;i<n;i++)
{
 arr[i]=input.nextInt();
}    
int max=arr[0];
int secmax=arr[0];
if(n<2){
    System.out.println("No Second");

}

for(int i=1;i<n;i++){
    if(arr[i]>max){
        secmax=max;
        max=arr[i];

    }
    else if(arr[i]<max && (secmax==max|| arr[i]>secmax)){
        secmax=arr[i];
    }

}

if(secmax==max){
    System.out.println("No largest");
}
else{
    System.out.println(secmax);
}
   

}}
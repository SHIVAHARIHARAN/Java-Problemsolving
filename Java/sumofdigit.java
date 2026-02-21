// package Java;
// import  java.util.*;
// public class sumofdigit {
//         public static void main(String[] args){
//         Scanner input = new Scanner(System.in);
//         int n = input.nextInt();
//         int sum=0;
//         while(n!=0){
//             int digit=n%10;
//             sum+=digit;
//             n=n/10;   
//         }
//         if(sum>9){
//         int sum2=0;
//         while (sum!=0) {
//             int digit = sum%10;
//             sum2+=digit;
//             sum=sum/10;
//     }
//     System.out.println(sum2);
//     }
//     else{
//         System.out.println(sum);
//     }
// } 
// }

// package Java;
// import  java.util.*;
// public class sumofdigit {
    
//     public static void main(String[] args) {

//         Scanner input = new Scanner(System.in);
//         int n = input.nextInt();
//         if(n<=0){
//             System.out.println("Invalid Input");
//         }
//         else{
//         int sum=n%9;
//         if(sum!=0){
//             System.out.println(sum);
//         }
//         else{
//             System.out.println(9);
//         }

        
//     }
// }
// }

package Java;
import  java.util.*;
public class sumofdigit {
    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] arr=line.split(" ");
        System.out.println(Arrays.toString(arr));
    }
    }
// package Java.Sorting;

// public class diag {
//     public static void main(String[] args) {
//         String word ="WATER";
//         for(int i=0;i<word.length();i++){
//             for(int j=0;j<word.length();j++){
//                 if(i==j || j==(word.length())-i-1){
//                     System.out.print(word.charAt(i));
//                 }
//                 else{
//                     System.out.print("  ");
//                 }      
//             }
//             System.out.println();
//         }
//     } 
// }

package Java.Sorting;

public class diag {
    public static void main(String[] args) {
        String word ="WATER";
        for(int i=0;i<word.length();i++){
            for(int j=0;j<word.length();j++){
                if(i==j){
                    System.out.print(word.charAt(i)+" ");
                }
                else if(( j==(word.length())-i-1)){
                    System.out.print(word.charAt(j)+" ");
                }
                else{
                    System.out.print("  ");
                }      
            }
            System.out.println();
        }
    } 
}

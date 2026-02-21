package Java;

import java.util.Arrays;

public class Anagram {

    public static void main(String[] args) {

        String s1="noon";
        String s2="oonn";

        if(isanagram(s1,s2)){
            System.out.println("its Anagram");
        }
        else{
            System.out.println("its not Anagram");

        }
    }
     public static boolean isanagram(String s1 , String s2){

        if(s1.length()!=s2.length()) return false;

        char[] arr1=s1.toCharArray();
         char[] arr2=s2.toCharArray();

         Arrays.sort(arr1);
         Arrays.sort(arr2);

       return  Arrays.equals(arr1,arr2);

        
    }

   
}
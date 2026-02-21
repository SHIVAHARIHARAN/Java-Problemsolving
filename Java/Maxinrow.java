package Java;
public class Maxinrow
{
 
    public static void main(String[] args) {
        int [][] nums={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},

        };

        result(nums);
    }


        public static void result(int[][] arr){
            
            for(int i=0;i<arr.length;i++){
                int max=arr[i][0];
                for(int j=0;j<arr[i].length;j++){
                    if(arr[i][j]>max){
                        max=arr[i][j];
                    }
                }
                System.out.println("max of row " +(i+1)+ " :" +max);
    
            }

        }
 
       
        }

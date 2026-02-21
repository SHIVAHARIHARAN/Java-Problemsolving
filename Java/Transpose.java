package Java;

public class Transpose {
    public static void main(String[] args) {
        int [][] nums=
        {
            {1,2,3},
            {4,5,6},
        };

        int rows=nums.length;
        int cols=nums[0].length;


        int[][] transpose = new int[cols][rows];

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                transpose[j][i]=nums[i][j];
            }
        }

        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
    }
    
}

package Java;

public class RevMdarr {
    public static void main(String[] args) {
        int[][] nums={
            {1,2,3,4},
            {5,6,7,8},

        };

        int[][] revarr;

        for(int i=nums.length-1;i>=0;i--){
            for(int j=nums[i].length-1;j>=0;j--){
                revarr[i][j]=nums[i][j];
            }

        }
        System.out.println(revarr);
    }
    
}

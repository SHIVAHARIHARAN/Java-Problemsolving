package Java;

public class Maxincol {
    public static void main(String[] args) {
        int[][] nums={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
        };

        for(int j=0;j<nums[0].length;j++){
            int max=nums[0][j];

            for(int i=0;i<nums.length;i++){
                if(nums[i][j]>max){
                    max=nums[i][j];
                }
            }
            System.out.println(max);
        }
        
    }
}

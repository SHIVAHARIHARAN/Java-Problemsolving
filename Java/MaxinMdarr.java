package Java;

public class MaxinMdarr {

    public static void main(String[] args) {
        
        int[][] nums={
            {101,2,3},
            {4,5,6},
            {7,8,100},

        };
        int max=nums[0][0];

        for(int i=0;i<nums.length;i++){

            for(int j=0;j<nums[i].length;j++){
                if(nums[i][j]>max){
                    max=nums[i][j];
                }
            }
            
            
        }
        System.out.println(max);
    }
    
}

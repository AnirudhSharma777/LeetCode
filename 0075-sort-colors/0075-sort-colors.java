class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;

        int zero = 0;
        int ones = 0;
    

        for(int i : nums){
            if(i == 0){
                zero++;
            }else if(i == 1){
                ones++;
            }
        }

        for(int i = 0; i<n; i++){
            if(zero-- > 0){
                nums[i] = 0;
            }else if(ones-- > 0){
                nums[i] = 1;
            }else{
                nums[i] = 2;
            }
        }
    }
}
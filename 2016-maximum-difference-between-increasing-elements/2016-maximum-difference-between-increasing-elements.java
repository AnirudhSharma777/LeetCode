class Solution {
    public int maximumDifference(int[] nums) {
        int n = nums.length;
        int maxDiff = -1;

        int i = 0;
        int j = 1;

        while(j < n){
            if(nums[i] >= nums[j]){
                i = j;
            }else{
                maxDiff = Math.max(maxDiff, nums[j] - nums[i]);
            }

            j += 1;
        }

        return maxDiff;
    }
}
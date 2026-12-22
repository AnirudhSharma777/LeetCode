class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        int ans = 0;
        int start = 0;
        int end = n-1;
        while(start <= end){
            ans = Math.max(ans,nums[start]+nums[end]);
            start++;
            end--;
        }

        return ans;
    }
}
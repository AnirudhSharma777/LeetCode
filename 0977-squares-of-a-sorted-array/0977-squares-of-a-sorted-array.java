class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int start = 0;
        int end = n-1;
        int index = n-1;
        int[] result = new int[n];

        while(start <= end){
            if(Math.abs(nums[start]) >= Math.abs(nums[end])){
                result[index] = nums[start] * nums[start];
                start++;
            }else{
                result[index] = nums[end] * nums[end];
                end--;
            }
            index--;
        }

        return result;
    }
}
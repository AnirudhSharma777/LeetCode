class Solution {
    public int[] plusOne(int[] nums) {
        int n = nums.length;
        int carry = 1;

        for(int i = n-1; i>=0; i--){
            int sum = nums[i] + carry;
            if(sum > 9){
                nums[i] = sum % 10;
                carry = sum /10;
            }else{
                nums[i] =  sum;
                carry = 0;
                break;
            }
        }

        if(carry != 0){
            int[] ans = new int[n + 1];
            ans[0] = carry;
            return ans;
        }

        return nums;
    }
}
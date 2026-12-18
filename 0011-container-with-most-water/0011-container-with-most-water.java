class Solution {
    public int maxArea(int[] height) {
        int n = height.length;

        int start = 0;
        int end = n-1;
        int maxWater = 0;
        int area = 0;

        while(start < end){
            area = Math.min(height[start], height[end]) * (end - start);
            maxWater = Math.max(maxWater, area);
            if(height[start] <= height[end]){
               start++;
            }else if(height[start] > height[end]){
                end--;
            }
        }

        return maxWater;
    }
}
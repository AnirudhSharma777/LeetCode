class Solution {

    // Solution using two pointer
    public int trap(int[] height){
        int n = height.length;
        int start = 0;
        int end = n-1;
        int lmax = 0;
        int rmax = 0;
        int water = 0;

        while(start < end){
            if(height[start] <= height[end]){
                lmax = Math.max(height[start],lmax);
                water += lmax - height[start];
                start++;
            }
            else{
                rmax = Math.max(height[end],rmax);
                water += rmax - height[end];
                end--;
            }
        }


        return water;
    }

    //  Solution using Prefix and Sufix 
    // public int trap(int[] height) {
    //     int n = height.length;
    //     int[] left = new int[n];
    //     int[] right = new int[n];
    //     int water = 0;

    //     for(int i = 0; i<n; i++){
    //         if(i == 0){
    //             left[0] = height[0];
    //             right[n-1] = height[n-1];
    //         }
    //         else{
    //             left[i] = Math.max(left[i-1],height[i]);
    //             right[n-i-1] = Math.max(right[n-i],height[n-i-1]);
    //         }
    //     }


    //     for(int i = 0; i<n; i++){
    //         water += Math.min(left[i],right[i]) - height[i];
    //     }

    //     return water;

    // }
}
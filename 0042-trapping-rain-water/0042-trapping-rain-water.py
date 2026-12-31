class Solution:
    def trap(self, height: list[int]) -> int:
        n = len(height)
        water = 0
        lmax = 0
        rmax = 0
        start = 0
        end = n-1
        
        while start < end:
            if height[start] <= height[end]:
                lmax = max(lmax,height[start])
                water += lmax - height[start]
                start += 1
            else:
                rmax = max(rmax,height[end])
                water += rmax - height[end]
                end -= 1
        

        return water

        
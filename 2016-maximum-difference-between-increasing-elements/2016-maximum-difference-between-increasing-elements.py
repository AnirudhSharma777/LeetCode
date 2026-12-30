class Solution:
    def maximumDifference(self, nums: list[int]) -> int:
        n = len(nums)
        maxDiff = -1

        i = 0
        j = 1

        while j < n:
            if nums[i] >= nums[j]:
                i = j
            else:
                maxDiff = max(maxDiff,nums[j] - nums[i])
                
            j += 1
        
        return maxDiff
            
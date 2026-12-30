class Solution:
    def findMiddleIndex(self, nums: list[int]) -> int:
        totalSum = sum(nums)
        n = len(nums)
        leftSum = 0
        rightSum = 0

        for i in range(0,n):
            rightSum = totalSum - leftSum - nums[i]

            if leftSum == rightSum:
                return i
            
            leftSum += nums[i]
        
        return -1
class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        n = len(nums)
        i = 0
        j = i+1

        while i <= j:
            if nums[i] + nums[j] == target:
                return [i,j]
            elif j == n-1:
                i += 1
                j = i+1
            else:
                j += 1
        

        return [-1,-1]
        
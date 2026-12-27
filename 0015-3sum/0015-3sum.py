class Solution:
    def threeSum(self, nums: list[int]) -> list[list[int]]:
        n = len(nums)
        nums.sort()
        ans:list[list[int]] = []

        for i in range(0,n-2):
            if i > 0 and nums[i] == nums[i-1]:
                continue
            
            start = i+1
            end = n-1
            
            while start < end:
                target = nums[i] + nums[start] + nums[end]

                if target == 0:
                    ans.append([nums[i],nums[start],nums[end]])

                    start += 1
                    end -= 1

                    while start < end and nums[start] == nums[start-1]:
                        start += 1
                    
                    while start < end and nums[end] == nums[end+1]:
                        end -= 1
                
                elif target > 0:
                    end -= 1
                else:
                    start += 1
        

        return ans
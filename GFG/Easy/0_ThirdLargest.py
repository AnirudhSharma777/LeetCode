"""
Problem Link : https://practice.geeksforgeeks.org/problems/third-largest-element/1
Platform     : GFG
Difficulty   : Easy
"""

class Solution:
    def thirdLargest(self, arr):
        # Return -1 if array has fewer than 3 elements
        if len(arr) < 3:
            return -1

        first = float('-inf')
        second = float('-inf')
        third = float('-inf')

        for num in arr:
            if num > first:
                third = second
                second = first
                first = num
            elif num > second:
                third = second
                second = num
            elif num > third:
                third = num

        # Return -1 if a valid 3rd largest element wasn't set
        return third if third != float('-inf') else -1

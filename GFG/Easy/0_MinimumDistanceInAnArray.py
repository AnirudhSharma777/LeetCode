"""
Problem Link : https://practice.geeksforgeeks.org/problems/minimum-distance-between-two-numbers/1
Platform     : GFG
Difficulty   : Easy
"""

class Solution:
    def minDist(self, arr, x, y):
        idx1 = -1
        idx2 = -1
        mini = float('inf')

        
        for i in range(len(arr)):
            if arr[i] == x:
                idx1 = i
            if arr[i] == y:
                idx2 = i
            
            if idx1 != -1 and idx2 != -1:
                mini = min(mini,abs(idx1-idx2))
        
        
        if mini == float('inf'):
            return -1
        
        return mini    
    

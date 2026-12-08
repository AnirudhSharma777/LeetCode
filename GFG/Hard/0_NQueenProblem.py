"""
Problem Link : https://practice.geeksforgeeks.org/problems/n-queen-problem0315/1
Platform     : GFG
Difficulty   : Hard
"""

class Solution:
    def nQueen(self, n: int) -> list[list[int]]:
        # code here
        matrix: list[list[int]] = []
        board = [[0] * n for _ in range(n)]
        
        self.helper(board,n,0,matrix)
        return matrix
    
    def helper(self,board,n,row,matrix) -> None:
        if row == n:
            ans = []
            for i in range(n):
                for j in range(n):
                    if board[i][j] == 1:
                        ans.append(j+1)
            
            matrix.append(ans)
            return
        
        for i in range(n):
            if self.isSafe(board,row,i,n):
                board[row][i] = 1
                self.helper(board,n,row+1,matrix)
                board[row][i] = 0
        
    
    def isSafe(self,board,row,col,n):
        
        # checking for row
        for i in range(n):
            if board[i][col] == 1:
                return False
        
        # checking for col
        for j in range(n):
            if board[row][j] == 1:
                return False
        
        #check upper diagonal on left side
        i = row - 1
        j = col - 1

        while i >= 0 and j >= 0:
            # inspect board[i][j]
            if board[i][j] == 1:
                return False
            i -= 1
            j -= 1
        
        # check upper diagonal on right side
        i,j = row-1,col+1
        while i>=0 and j < n:
            if board[i][j] == 1:
                return False
            
            i -= 1
            j += 1
        
        
        return True

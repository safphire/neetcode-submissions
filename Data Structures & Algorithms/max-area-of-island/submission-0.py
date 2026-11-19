class Solution:
    def maxAreaOfIsland(self, grid: List[List[int]]) -> int:
        def findArea(r, c, area):
            if c < 0 or c >= len(grid[0]) or r < 0 or r >= len(grid) or grid[r][c] == 0:
                return area
            
            grid[r][c] = 0
            area = 1 + findArea(r+1, c, area) + findArea(r, c+1, area) + findArea(r-1, c, area) + findArea(r, c-1, area)
            return area
        
        maxArea = 0
        for i in range(len(grid)):
            for j in range(len(grid[0])):
                if grid[i][j] == 1:
                    maxArea = max(maxArea, findArea(i, j, 0))
        return maxArea
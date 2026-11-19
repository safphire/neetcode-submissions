class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        def clearIsland(r, c):
            if (r < 0 or c < 0 or r > len(grid)-1 or c > len(grid[0])-1 )or grid[r][c] == '0':
                return
            else:
                grid[r][c] = '0'
                clearIsland(r+1,c)
                clearIsland(r,c+1)
                clearIsland(r-1,c)
                clearIsland(r,c-1)
        
        res = 0
        for i in range(len(grid)):
            for j in range(len(grid[0])):
                if grid[i][j] == '1':
                    clearIsland(i, j)
                    res += 1
        return res
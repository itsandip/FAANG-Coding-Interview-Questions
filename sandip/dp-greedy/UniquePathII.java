//Approach 1: 2D DP (Easy to Understand)
class Solution {
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        if(grid[0][0] == 1) return 0;
        
        int[][] dp = new int[m][n];
        dp[0][0] = 1;
        
        // First column
        for(int i = 1; i < m; i++) {
            if(grid[i][0] == 0)
                dp[i][0] = dp[i-1][0];
        }
        
        // First row
        for(int j = 1; j < n; j++) {
            if(grid[0][j] == 0)
                dp[0][j] = dp[0][j-1];
        }
        
        // Fill rest
        for(int i = 1; i < m; i++) {
            for(int j = 1; j < n; j++) {
                if(grid[i][j] == 0) {
                    dp[i][j] = dp[i-1][j] + dp[i][j-1];
                }
            }
        }
        
        return dp[m-1][n-1];
    }
}

// Complexity

// Time: O(m × n)

// Space: O(m × n)

// Approach 2: Space Optimized (1D DP)
// Since each row depends only on:

// current row

// previous row

// We can use 1D array.

class Solution {
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        int[] dp = new int[n];
        dp[0] = grid[0][0] == 1 ? 0 : 1;
        
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                
                if(grid[i][j] == 1) {
                    dp[j] = 0;
                } else if(j > 0) {
                    dp[j] += dp[j-1];
                }
            }
        }
        
        return dp[n-1];
    }
}

// ⏱ Optimized Complexity

// Time: O(m × n)

// Space: O(n) ⭐

// Important Edge Cases

// Start cell is obstacle → return 0

// End cell is obstacle → return 0

// Entire row blocked → paths become 0

// Single cell grid

// Interview Pattern Recognition

// This problem is:

// ✅ Grid DP

// ✅ Counting paths

// ✅ Obstacle handling

// ❌ Not Greedy

// ❌ Not Graph BFS

// Whenever you see:

// Grid

// Move only right/down

// Count total ways

// 👉 Think 2D DP
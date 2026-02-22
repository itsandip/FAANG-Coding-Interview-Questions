// class Solution {
//     public int minPathSum(int[][] grid) {
//         int m = grid.length;
//         int n = grid[0].length;

//         int[][] dp = new int[m][n];

//         dp[0][0] = grid[0][0];

//         // first row
//         for(int j = 1; j < n; j++)
//             dp[0][j] = dp[0][j-1] + grid[0][j];

//         // first column
//         for(int i = 1; i < m; i++)
//             dp[i][0] = dp[i-1][0] + grid[i][0];

//         // rest
//         for(int i = 1; i < m; i++) {
//             for(int j = 1; j < n; j++) {
//                 dp[i][j] = grid[i][j] + 
//                            Math.min(dp[i-1][j], dp[i][j-1]);
//             }
//         }

//         return dp[m-1][n-1];
//     }
// }

// Time: O(m × n)

// Space:

// 2D DP → O(m × n)


class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[] dp = new int[n];

        dp[0] = grid[0][0];

        // first row
        for(int j = 1; j < n; j++)
            dp[j] = dp[j-1] + grid[0][j];

        for(int i = 1; i < m; i++) {
            dp[0] += grid[i][0];

            for(int j = 1; j < n; j++) {
                dp[j] = grid[i][j] + 
                        Math.min(dp[j], dp[j-1]);
            }
        }

        return dp[n-1];
    }
}

// Complexity

// Time: O(m × n)

// Space:

// 1D DP → O(n)


// 🧠 Pattern Recognition (Important for FAANG Prep)

// Whenever you see:

// Grid

// Move only right/down

// Min/Max path

// Count paths

// 👉 Think: Grid Dynamic Programming

// This is the same pattern family as:

// Unique Paths

// Unique Paths II

// Triangle Minimum Path

// Dungeon Game
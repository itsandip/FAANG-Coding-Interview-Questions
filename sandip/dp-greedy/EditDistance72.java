// class Solution {
//     public int minDistance(String word1, String word2) {
//         int[][] dp =new int[word1.length()][word2.length()];
//         for (int i = 0; i < rows; i++) {
//              Arrays.fill(dp[i], -1);
// }
//         return minNumber(word1,word2,word1.length()-1,word2.length()-1,dp);
//     }

//     public int minNumber(String s1, String s2, int i, int j, int[][]dp){
//         if(i<0) return j+1;
//         if(j<0) return i+1;
//         if(dp[i][j]!=-1) return dp[i][j];

//         if(s1.charAt(i)==s2.charAt(j)) return minNumber(s1,s2,i-1,j-1);
//         return 1+Math.min(minNumber(s1,s2,i-1,j),Math.min(minNumber(s1,s2,i,j-1),minNumber(s1,s2,i-1,j-1)));
//     }
// }

class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        
        int[][] dp = new int[m + 1][n + 1];
        
        // Base cases
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;   // delete all characters
        }
        
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;   // insert all characters
        }
        
        // Fill DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j], // delete
                        Math.min(
                            dp[i][j - 1], // insert
                            dp[i - 1][j - 1] // replace
                        )
                    );
                }
            }
        }
        
        return dp[m][n];
    }
}

// Time  = O(m × n)
// Space = O(m × n)
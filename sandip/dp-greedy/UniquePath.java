// Bottom up DP
// class Solution {
//     public int uniquePaths(int m, int n) {
//         int table[][]=new int[m][n];

//         for(int i=0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 if(i==0||j==0){
//                     table[i][j]=1;
//                 }else{
//                     table[i][j]=table[i][j-1] + table[i-1][j];
//                 }
//             }
//         }
//        return table[m-1][n-1];
//     }
// }


// class Solution {
//     public int uniquePaths(int m, int n) {
//        int[] dp=new int[n];
//        Arrays.fill(dp,1);

//        for(int i=1;i<m;i++){
//             for(int j=1;j<n;j++){
//                 dp[j]=dp[j]+dp[j-1];
//             }             
//        }
//        return dp[n-1];
//     }
// }

// ⏱ Time: O(m × n)
// 📦 Space: O(n)

class Solution {
    public int uniquePaths(int m, int n) {
        long res = 1;
        int total = m + n - 2;
        int r = Math.min(m - 1, n - 1);

        for(int i = 1; i <= r; i++) {
            res = res * (total - r + i) / i;
        }

        return (int) res;
    }
}
// Time Complexity
// O(min(m, n))
// Space Complexity
// O(1)
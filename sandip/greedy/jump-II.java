//################# GREEDY###############

class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }

        return jumps;
    }
}

// #### Recursion ###

// class Solution {
//     public int jump(int[] nums) {
//         return solve(nums, 0);
//     }

//     private int solve(int[] nums, int index) {

//         // Reached end
//         if (index >= nums.length - 1) {
//             return 0;
//         }

//         // Stuck
//         if (nums[index] == 0) {
//             return 1000000;   // treat as infinity
//         }

//         int minJumps = 1000000;

//         for (int step = 1; step <= nums[index]; step++) {
//             int nextIndex = index + step;
//             if (nextIndex < nums.length) {
//                 int result = solve(nums, nextIndex);
//                 minJumps = Math.min(minJumps, result);
//             }
//         }

//         return 1 + minJumps;
//     }
// }



//############# BOTTOM UP ###############
// class Solution {
//     public int jump(int[] nums) {
//         int n = nums.length;
//         int[] dp = new int[n];
        
//         // Initialize all values as large
//         for (int i = 1; i < n; i++) {
//             dp[i] = Integer.MAX_VALUE;
//         }

//         dp[0] = 0;

//         for (int i = 0; i < n; i++) {
//             for (int j = 1; j <= nums[i] && i + j < n; j++) {
//                 dp[i + j] = Math.min(dp[i + j], dp[i] + 1);
//             }
//         }

//         return dp[n - 1];
//     }
// }


// ############ TOP DOWN #######################

// class Solution {
//     public int jump(int[] nums) {
//         int n = nums.length;
//         int[] dp = new int[n];
        
//         // Fill with -1 meaning not computed
//         for (int i = 0; i < n; i++) {
//             dp[i] = -1;
//         }
        
//         return minJumps(nums, 0, dp);
//     }

//     private int minJumps(int[] nums, int i, int[] dp) {
//         if (i >= nums.length - 1) {
//             return 0;
//         }

//         if (nums[i] == 0) {
//             return Integer.MAX_VALUE;
//         }

//         if (dp[i] != -1) {
//             return dp[i];
//         }

//         int min = Integer.MAX_VALUE;

//         for (int j = 1; j <= nums[i] && i + j < nums.length; j++) {
//             int result = minJumps(nums, i + j, dp);

//             if (result != Integer.MAX_VALUE) {
//                 min = Math.min(min, 1 + result);
//             }
//         }

//         dp[i] = min;  // store result
//         return dp[i];
//     }
// }



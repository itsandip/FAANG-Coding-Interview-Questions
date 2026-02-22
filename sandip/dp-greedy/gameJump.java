class Solution {
   public boolean canJump(int[] nums) {
      int max_ind=0;
      for(int i=0;i<nums.length;i++){
            if(max_ind<i) return false;          
            if(max_ind>=nums.length-1) return true;  // stop and reteurn jump is already reached the target
            max_ind=Math.max(max_ind,i+nums[i]);
      }
      return true;
   }



}



//  public boolean canJump(int[] nums) {
//          int jumps = 0;
//         int currentEnd = 0;
//         int farthest = 0;

//         for (int i = 0; i < nums.length - 1; i++) {
//             farthest = Math.max(farthest, i + nums[i]);

//             if (i == currentEnd) {
//                 jumps++;
//                 currentEnd = farthest;
//             }
//         }

//         return jumps!=0;
//     }
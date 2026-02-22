class Solution {
    public boolean canReach(int[] arr, int start) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);

        while (!queue.isEmpty()) {
            int curr = queue.poll();

            // Already visited
            if (arr[curr] < 0) continue;

            if (arr[curr] == 0) return true;

            int jump = arr[curr];

            if (curr + jump < arr.length)
                queue.add(curr + jump);

            if (curr - jump >= 0)
                queue.add(curr - jump);

            // mark visited
            arr[curr] = -arr[curr];
        }

        return false;
    }
}


// ##### Recursion ########
// class Solution {
//     public boolean canReach(int[] arr, int start) {
//         if (start < 0 || start >= arr.length || arr[start] < 0)
//             return false;

//         if (arr[start] == 0)
//             return true;

//         int jump = arr[start];
//         arr[start] = -arr[start];  // mark visited

//         return canReach(arr, start + jump) ||
//                canReach(arr, start - jump);
//     }
// }

// ### BFS ######
// class Solution {
//     public boolean canReach(int[] arr, int start) {
//         int n = arr.length;
//         Queue<Integer> queue = new LinkedList<>();
//         queue.offer(start);

//         while (!queue.isEmpty()) {
//             int curr = queue.poll();

//             // Already visited
//             if (arr[curr] < 0) continue;

//             // Found zero
//             if (arr[curr] == 0) return true;

//             int jump = arr[curr];

//             // Mark visited immediately
//             arr[curr] = -arr[curr];

//             int forward = curr + jump;
//             int backward = curr - jump;

//             if (forward < n) queue.offer(forward);
//             if (backward >= 0) queue.offer(backward);
//         }

//         return false;
//     }
// }


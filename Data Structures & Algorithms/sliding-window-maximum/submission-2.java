class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n  = nums.length;
        int[] output = new int[n-k+1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]);
        for(int right = 0;right<n;right++){
            pq.offer(new int[]{nums[right],right});
            if(right>=k-1){
                while(pq.peek()[1]<= right-k){
                    pq.poll();
                }
                 output[right - k + 1] = pq.peek()[0];
            }

        }
        return output;
    }
}

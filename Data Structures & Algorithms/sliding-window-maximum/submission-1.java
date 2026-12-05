class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int[] result = new int[nums.length-k+1];
        int t = 0;
        for(int i=0; i<nums.length; i++) {
            pq.add(nums[i]);
            if(i<k-1) {
                continue;
            }
            result[t++] = pq.peek();

            pq.remove(nums[i-k+1]);
        }
        return result;
    }
}

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        TreeMap<Integer,Integer> treeMap = new TreeMap<>(Collections.reverseOrder());
        int[] result = new int[nums.length-k+1];
        int t = 0;
        for(int i=0; i<nums.length; i++) {
            treeMap.put(nums[i], treeMap.getOrDefault(nums[i], 0)+1);
            
            if(i<k-1) {
                continue;
            }
            result[t++] = treeMap.keySet().iterator().next();

            if(treeMap.getOrDefault(nums[i-k+1], 0) == 1) {
                treeMap.remove(nums[i-k+1]);
            } else {
                treeMap.put(nums[i-k+1], treeMap.get(nums[i-k+1])-1);
            }
            
        }
        return result;
    }
}

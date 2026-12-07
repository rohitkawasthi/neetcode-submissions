class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int currSum = 0;
        int count=0;
        for(int i=0; i<nums.length; i++) {
            currSum += nums[i];
            int diff = currSum-k;
            if(diff == 0){
                count++;
            }
            count += map.getOrDefault(diff,0);
            map.put(currSum, map.getOrDefault(currSum,0)+1);
        }
        return count;
    }
}
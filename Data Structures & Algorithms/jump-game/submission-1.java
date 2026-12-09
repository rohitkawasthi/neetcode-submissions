class Solution {
    public boolean canJump(int[] nums) {
        boolean cache[][] = new boolean[nums.length][nums.length];
        boolean cacheToBeChecked[][] = new boolean[nums.length][nums.length];
        return helper(nums, 0, nums[0], cache, cacheToBeChecked);
    }

    private boolean helper(int[] nums, int index, int step, boolean cache[][], boolean cacheToBeChecked[][]) {
        //base condition
        if(index+step >= nums.length-1 ) {
            return true;
        }
        if(step < 1) {
            return false;
        }
        if(cacheToBeChecked[index][step] != false) {
            return cache[index][step];
        }
        
        cache[index][step-1] = helper(nums, index, step-1, cache, cacheToBeChecked);
        cache[index+step][index+step] = helper(nums, index+step, nums[index+step], cache, cacheToBeChecked);
        cache[index][step] = cache[index][step-1] || cache[index+step][index+step];
        cacheToBeChecked[index][step] = cacheToBeChecked[index][step-1] = cacheToBeChecked[index+step][index+step] = true;
        return cache[index][step];
    }
}

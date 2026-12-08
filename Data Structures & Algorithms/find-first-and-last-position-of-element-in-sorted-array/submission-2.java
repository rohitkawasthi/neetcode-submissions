class Solution {
    public int[] searchRange(int[] nums, int target) {
        int lowerBound = lowerBound(nums, target);
        if(lowerBound>nums.length-1 || nums[lowerBound]!=target) {
            return new int[]{-1,-1};
        }
        int upperBound = upperBound(nums, target);
        return new int[]{lowerBound, upperBound-1};
    }

    private int lowerBound(int[] nums, int target) {
        int low=0;
        int high=nums.length;
        while(low<high) {
            int mid = low+(high-low)/2;
            if(nums[mid]<target) {
                low = mid+1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    private int upperBound(int[] nums, int target) {
        int low=0;
        int high=nums.length;
        while(low<high) {
            int mid = low+(high-low)/2;
            if(nums[mid]<=target) {
                low = mid+1;
            } else {
                high = mid;
            }
        }
        return low;
    }

}
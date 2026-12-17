class Solution {
    public void sortColors(int[] nums) {
        int startingPositions[] = {-1,-1,-1};
        for(int i=0; i<nums.length; i++) {
            if(nums[i]==0) {
                if(startingPositions[1]!=-1) {
                    nums[i] = 1;
                    nums[startingPositions[1]] = 0;
                    startingPositions[1]++;
                }
                if(startingPositions[2]!=-1) {
                    nums[startingPositions[2]] = nums[i];
                    nums[i] = 2;
                    startingPositions[2]++;
                }
            } else
                if(nums[i]==1) {
                    if(startingPositions[2]!=-1) {
                        nums[i] = 2;
                        nums[startingPositions[2]] = 1;
                        if(startingPositions[1] == -1) {
                            startingPositions[1] = startingPositions[2];
                        }
                        startingPositions[2]++;
                    }
                    if(startingPositions[1] == -1) {
                        startingPositions[1] = i;
                    }
                } else
                    if(startingPositions[2] == -1) {
                        startingPositions[2] = i;
                    }
        }
    }
}
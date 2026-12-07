class Solution {
    /*
        [2,-1,1,2]
        [2,1,2,4]
        [found, N, found, found]
    */
    public int subarraySum(int[] nums, int k) {
        int[] prefixSum = new int[nums.length];
        prefixSum[0] = nums[0];
        Map<Integer,List<Integer>> map = new HashMap<>();
        map.put(prefixSum[0], new ArrayList<>(Arrays.asList(0)));
        for(int i=1; i<nums.length; i++) {
            prefixSum[i] = prefixSum[i-1]+nums[i];
            List<Integer> list = map.getOrDefault(prefixSum[i], new ArrayList<>());
            list.add(i);
            map.put(prefixSum[i], list);
        }

        int count = 0;
        for(int i=0; i<nums.length; i++) {
            int diff = prefixSum[i]-k;
            if(diff == 0){
                count++;
            }
            List<Integer> list = map.get(diff);
            if(list != null) {
                int index = Collections.binarySearch(list, i);
                if(index < 0) {
                    index = -index-1;
                }
                count += index;
            }
        }
        return count;
    }
}
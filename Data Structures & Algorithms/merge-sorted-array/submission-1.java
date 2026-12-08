class Solution {
    /*
        [1,2,0,0,0] [3,4,5]
        [0,0,0,1,2] [3,4,5]
        [1,2,0,1,2] [3,4,5]

        [0,0,0,4,5] [1,2,3]
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for(int i=m-1; i>=0&&n>0; i--) {
            nums1[i+n] = nums1[i];
            nums1[i] = 0;
        }
        int i=n, j=0, k=0;
        while(i<m+n && j<n) {
            if(nums1[i]==nums2[j]) {
                nums1[k++] = nums1[i++];
                nums1[k++] = nums2[j++];
            } else
                if(nums1[i] < nums2[j]) {
                    nums1[k++] = nums1[i++];
                } else {
                    nums1[k++] = nums2[j++];
                }
        }
        while(i<m+n) {
            nums1[k++]=nums1[i++];
        }
        while(j<n) {
            nums1[k++]=nums2[j++];
        }
    }
}
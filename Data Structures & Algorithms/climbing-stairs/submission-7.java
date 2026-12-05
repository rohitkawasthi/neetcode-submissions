class Solution {
    /*
        n=4
        dp[3] + dp[2]
    */
    public int climbStairs(int n) {
        int prevToPrev = 0;
        int prev = 1;
        int curr = 0;
        for(int i=0; i<n; i++) {
            curr = prevToPrev + prev;
            prevToPrev = prev;
            prev = curr;
        }
        return curr;
    }
}

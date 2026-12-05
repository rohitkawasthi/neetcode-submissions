class Solution {
    /*
        minCost(7) = min(cost[6]+minCost(6), 0+minCost(5))
        minCost(6) = min(cost[5]+minCost(5), cost[4]+minCost(4)) = min()
        minCost(5) = min(cost[4]+minCost(4), cost[3]+minCost(3)) = min(1+2, 2+2) = 3
        minCost(4) = min(cost[3]+minCost(3), cost[2]+minCost(2)) = min(2+2, 1+1) = 2
        minCost(3) = min(cost[2]+minCost(2), cost[1]+minCost(1)) = min(1+1, 2+0) = 2
        minCost(2) = min(cost[1]+minCost(1), cost[0]+minCost(0)) = min(2+0, 1+0) = 1
        minCost(1) = 0
        minCost(0) = 0
    */

    public int minCostClimbingStairs(int[] cost) {
        int minCost[] = new int[cost.length+1];
        Arrays.fill(minCost, -1);
        return minCostClimbingStairsRecursive(cost, cost.length, minCost);
    }

    private int minCostClimbingStairsRecursive(int[] cost, int n, int minCost[]) {
        if(n<=1) {
            return 0;
        }
        if(minCost[n]!=-1) {
            return minCost[n];
        }
        minCost[n-1] = minCostClimbingStairsRecursive(cost, n-1, minCost);
        minCost[n-2] = minCostClimbingStairsRecursive(cost, n-2, minCost);
        minCost[n] = Math.min(cost[n-1]+minCost[n-1], cost[n-2]+minCost[n-2]);
        return minCost[n];
    }
}

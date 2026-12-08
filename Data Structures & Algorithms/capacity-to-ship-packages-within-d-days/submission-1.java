class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = Arrays.stream(weights).max().getAsInt();
        int high = Arrays.stream(weights).sum();

        while(low<high) {
            int mid = low+(high-low)/2;
            int daysCalculated = calculateDays(weights, mid);
            if(daysCalculated>days){
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    private int calculateDays(int[] weights, int minWeight) {
        int days = 1;
        int dailyWeight = weights[0];
        for(int i=1; i<weights.length; i++) {
            // if(weights[i]<weights[i-1] || dailyWeight+weights[i]>minWeight) {
            if(dailyWeight+weights[i]>minWeight) {
                dailyWeight = weights[i];
                days++;
            } else {
                dailyWeight += weights[i];
            }
        }
        return days;
    }
}
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int minHrsPerPile = h/piles.length;
        int maxBananaInSinglePile = Arrays.stream(piles).max().getAsInt();
        int minBananaInSinglePile = Arrays.stream(piles).min().getAsInt();
        int possibleMinEatingSpeed = (int)Math.ceil(maxBananaInSinglePile*1.0/minHrsPerPile);
        int lowestPossibleMinEatingSpeed = (int)Math.ceil(minBananaInSinglePile*1.0/minHrsPerPile);
        //System.out.println("minBananaInSinglePile : "+minBananaInSinglePile+", minHrsPerPile : "+minHrsPerPile+", lowestPossibleMinEatingSpeed : "+lowestPossibleMinEatingSpeed+", possibleMinEatingSpeed : "+possibleMinEatingSpeed);
        int low = lowestPossibleMinEatingSpeed;
        int high = possibleMinEatingSpeed;
        while(low<high) {
            int mid = (low+high)/2;
            int hrs = hours(piles, mid);
            //System.out.println("high : "+high+", low : "+low+", mid : "+mid+", hrs : "+hrs);
            if(hrs>h) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    private int hours(int[] piles, int speed) {
        int hrs = 0;
        for(int pile : piles) {
            hrs += (int)Math.ceil(pile*1.0/speed);
        }
        return hrs;
    }
}

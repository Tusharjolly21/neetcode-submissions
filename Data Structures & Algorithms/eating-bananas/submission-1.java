class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxPile = 0;
        for(int p:piles){
            maxPile = Math.max(maxPile,p);
        }
        if(piles.length==h) return maxPile;
        int low = 0;
        int high = maxPile;
        int res = Integer.MAX_VALUE;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isAnswer(piles,mid,h)){
                res = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return res;
    }
    private boolean isAnswer(int[] piles, int ans, int h){
        int hours = 0;
        for(int p:piles){
            hours+=Math.ceil((double)p/ans);
        }
        return (hours<=h);
    }
}


//Input: piles = [1,4,3,2], h = 9 
//Output: 2
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int high = 0;
        int mid = 0;
        for(int i = 0;i<piles.length;i++){
            if(piles[i]>high){
                high = piles[i];
            }
        }
         int ans = -1;
        int low = 1;
        while(low<=high){
            mid = low+(high-low)/2;
            int sum = 0;
           
            for(int i = 0;i<piles.length;i++){
                sum +=Math.ceil((double) piles[i]/mid);
            }
            if(sum<=h){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }
}

class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>(); 
        if(nums.length == 0){
            return 0;
        }
        int count = 1;
        int maxi = 1;
        for(int i = 0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(int num:set){
            if(!set.contains(num-1)){
                int j =1;
                while(set.contains(num+j++)){
                    count++;
                }
                 maxi = Math.max(count,maxi);
                 count = 1;
            }
        }
        return maxi;
    }
}

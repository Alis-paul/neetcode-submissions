class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();
        int count = 1;
        int fcount = 1;
        if(nums.length == 0){
            return 0;
        }
        for(int i = 0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(int num :set){
            if(!set.contains(num-1)){
                int j = 1;
               while(set.contains(num+j)){
                    j++;
                    count++;
               }
                fcount = Math.max(count,fcount);
                count = 1;
            }
        }
        return fcount;
    }
}

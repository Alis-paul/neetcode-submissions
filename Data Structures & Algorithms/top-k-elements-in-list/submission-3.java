class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        List<Integer>[] bucket = new List[nums.length+1];
        for(Map.Entry<Integer,Integer> e : map.entrySet()){
            int h = e.getValue();
            if(bucket[h]==null){
                bucket[h] = new ArrayList<>();
            }
            bucket[h].add(e.getKey());
        }
        int[] res = new int[k];
        int j = 0;
        for(int i = bucket.length-1;i>=0;i--){
             if (bucket[i] == null) continue;
            for(int num: bucket[i]){
                   if (j < k) res[j++] = num;
            }
        }
        return res;
    }
}
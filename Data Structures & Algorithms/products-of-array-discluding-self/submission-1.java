class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] arr = new int[nums.length];
        int[] suffix = new int[nums.length];
        int[] prefix = new int[nums.length];
        Arrays.fill(suffix,1);
        Arrays.fill(prefix,1);
        int sum = 1;
        int j = 0;
        for(int i = 1;i<n;i++){
            sum *= nums[j++];
            prefix[i] = sum;
        }
        sum = 1;
        j = n-1;
        for(int i = n-2;i>=0;i--){
            sum *= nums[j--];
            suffix[i] = sum;
        }
        for(int i = 0;i<n;i++){
            arr[i] = prefix[i]*suffix[i];
        }
        return arr;
        
    }
}  

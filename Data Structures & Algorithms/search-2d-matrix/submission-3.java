class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int low = 0;
        int high = matrix.length-1;
        int ans = 0;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(target>=matrix[mid][0]&&target<=matrix[mid]
            [matrix[0].length-1]){
                ans = mid;
                break;
            }
            else if(target<matrix[mid][0]){
                high = mid - 1;
            }
            else{
                low = mid+1;
            }
        }
        low = 0;
        high = matrix[0].length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(target==matrix[ans][mid]){
                return true;
            }
            else if(target<matrix[ans][mid]){
                high = mid-1;
            }
            else{
                low = mid +1;
            }
        }
        return false;
    }
}

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int colMax = matrix[0].length-1;
        int rowMax = matrix.length-1;
        int mid = -1;
        int row_mid = -1;
        int low = 0;
        int high = rowMax;
        while(low<=high){
             mid = low+(high-low)/2;
            if(matrix[mid][0]<=target&& matrix[mid][colMax]>=target){
                row_mid = mid;
                break;
            }
            else if(target<matrix[mid][0]){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        if(row_mid == -1){
            return false;
        }
        int col_mid = -1;
        low = 0;
        high = colMax;
        while(low<=high){
             mid = low+(high-low)/2;
            if(target==matrix[row_mid][mid]){
                return true ;
            }
            else if(target<matrix[row_mid][mid]){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return false;
    }
}

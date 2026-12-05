class Solution {
    public int findKthPositive(int[] arr, int k) {
        int low = 0, high = arr.length-1, missingCount = 0;
        while(low <= high){
            int mid = low + (high-low) / 2;
            missingCount = arr[mid] - (mid+1);
            if(missingCount < k){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        return low + k;
    }
}
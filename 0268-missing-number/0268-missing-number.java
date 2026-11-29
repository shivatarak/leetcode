class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int low=0;
        int high=n;
        while(low<high){
            int mid=low+(high-low)/2;
            if(nums[mid]==mid){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        return low;
    }
}
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] right = new int [nums.length];
        right[nums.length-1] = nums[nums.length-1];
        for(int i = nums.length-2 ; i>=0 ; i--)
        {
            right[i] = right[i+1] * nums[i];
        }
        right[0] = right[1];
        int left = nums[0];
        for(int i = 1 ; i < nums.length-1 ;i++)
        {
            right[i] = right[i+1] * left;
            left*=nums[i];
        }
        right[nums.length-1] = left;
        return right;
    }
}  

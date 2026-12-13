class Solution 
{
    public int[] productExceptSelf(int[] nums) 
    {
        int [] left = new int [nums.length];
        left[0] = nums[0];
        for(int i = 1 ; i<nums.length ; i++)
        {
            left[i] = left[i-1]*nums[i];
        }
        int [] right = new int [nums.length];
        right[nums.length-1] = nums[nums.length-1];
        for(int i = nums.length-2 ; i>=0 ; i--)
        {
            right[i] = right[i+1] * nums[i];
        }
        int [] output = new int [nums.length];
        output[0] = right[1];
        output[nums.length-1] = left[nums.length-2];
        for(int i = 1 ; i<nums.length-1 ; i++)
        {
            output[i] = left[i-1] * right[i+1];
        }
        return output;
    }
}  

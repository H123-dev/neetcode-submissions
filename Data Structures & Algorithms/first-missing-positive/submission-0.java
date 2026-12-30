class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for(int i = 0 ; i< nums.length ; i++) {
            if(nums[i]<0)
                nums[i] = 0;
        }
        // anyNum thats ==0 || >n is worthless and any -1 is a mark saying this index+1 is a value that was seen
        for(int i = 0 ; i< nums.length ; i++) {
            int currValue = nums[i];
            if(currValue<=0)
                continue;
            if(currValue > n) 
                continue;
            int otherValue = nums[currValue-1];
            nums[currValue-1] = -1;//mark as seen
            if(currValue!=otherValue&&otherValue>0) {
                nums[i] = otherValue;
                i--;//stand still
            }  
        }
        for(int i = 0; i<n ;i++) {
            if(nums[i]!=-1)
                return i+1;
        }
        return n+1;   
    }
}
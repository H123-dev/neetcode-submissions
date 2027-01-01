class Solution {
    public int search(int[] nums, int target) {
        /*
            a "rotated" sorted arr is just 2 sorted arrs that are sepreated by index x 
            for ex the rotated arr [3,4,5,6,1,2] is just [3,4,5,6] [1,2] 
            so we find the index seperating them for here its 4 then we do 0->index-1(including) and index->endofarr
            then we bin search and ez
        */

        int left = 0;
        int right = nums.length-1;
        int middle = (left+right)/2;
        while(left<right&&!(nums[left]<=nums[middle] && nums[middle] <= nums[right])) {
            if(nums[left]>nums[middle])
                right = middle;
            else
                left = middle+1;
            middle = (left+right)/2;
        }

        //now left holds index of start of 2nd arr (including) and end of arr1 (excluding)
        int breakPoint = left;

        //search side A 
        left = 0;
        right = breakPoint-1;
        middle = (left+right)/2;
        while(left<=right) {
            if(nums[middle]>target)
                right = middle-1;
            else if(nums[middle]<target)
                left = middle+1;
            else
                return middle;
            middle = (left+right)/2;
        }

        //search side B
        left = breakPoint;
        right = nums.length-1;
        middle = (left+right)/2;
        while(left<=right) {
            if(nums[middle]>target)
                right = middle-1;
            else if(nums[middle]<target)
                left = middle+1;
            else
                return middle;
            middle = (left+right)/2;
        }

        //found none
        return -1;
    }
}

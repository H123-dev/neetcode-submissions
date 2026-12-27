class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0 ; i<nums.length-1 ;i++) {
            //skip outer dups
            if(i!=0&&nums[i]==nums[i-1])
                continue;
            int currValue = nums[i];
            int start = i+1;
            int end = nums.length-1;
            int target = currValue*-1;
            while(start<end) {
                int neededValue = target - nums[start];
                if(neededValue==nums[end]) {
                    //add found list
                    result.add(List.of(currValue,nums[start],nums[end]));

                    //avoid inner dups
                    while(start<end && nums[start]==nums[start+1])
                        start++;
                    start++;
                    while(end>start && nums[end]==nums[end-1])
                        end--;
                    end--;
                }
                else if(neededValue > nums[end])
                    start++;
                else
                    end--;
            }
        }
        return result;
    }
}

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numsSet = new HashSet<>();
        for(int i = 0 ; i <nums.length ; i++) {
            numsSet.add(nums[i]);
        }
        Set<Integer> seen = new HashSet<>();
        int maxSeq = 0;
        for(int i = 0; i<nums.length ; i++) {
            int curr = nums[i];
            if(numsSet.contains(curr-1))
                continue;
            int currSeq = 1;
            while(!seen.contains(curr) && numsSet.contains(curr+1)) {
                seen.add(curr);
                curr++;
                currSeq++;
            }
            if(currSeq > maxSeq)
                maxSeq = currSeq;
        }

        return maxSeq;
    }
}

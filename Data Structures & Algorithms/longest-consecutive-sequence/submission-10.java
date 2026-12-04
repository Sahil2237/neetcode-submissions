class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0)
        {
            return 0;
        }
        if(nums.length==1)
        {
            return 1;
        }
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        int counter = 0;
        int maxCounter = 0;
        int initial = nums[0];
        // 2,3,4,4,5,10,20
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] - nums[i - 1] == 1 || nums[i] - nums[i - 1] == -1) {
                counter++;
            } else if (nums[i] - nums[i - 1] == 0) {
            } else {
                counter = 0;
            }
            maxCounter = Math.max(maxCounter, counter);
        }
        return maxCounter+1;
    }
}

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
        int index=0;
        while(index<nums.length)
        {
            if(initial!=nums[index])
            {
                initial = nums[index];
                counter=0;
            }
            while(index<nums.length && nums[index]==initial)
            {
                index++;
            }
            counter++;
            initial++;
            maxCounter = Math.max(maxCounter,counter);
        }
        return maxCounter;
    }
}

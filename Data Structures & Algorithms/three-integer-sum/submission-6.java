class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> integerList = new ArrayList();
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>0) break;
            if(i>0 && nums[i]==nums[i-1])
            {
                continue;
            }
            int l= i+1;
            int r = nums.length-1;
            int target = nums[i];
            while(l<r)
            {
                if(nums[l]+ nums[r]==-target)
                {
                    List<Integer> list = new ArrayList();
                    list.add(target);
                    list.add(nums[l]);
                    list.add(nums[r]);
                    integerList.add(list);

                    l++;
                    r--;
                    while(l<r && nums[l]==nums[l-1])
                    {
                        l++;
                    }
                }
                else if(nums[l]+ nums[r]>-target)
                {
                    r--;
                    continue;
                }
                else{
                    l++;
                    continue;
                }


            }
        }
        return integerList;  
    }  

}

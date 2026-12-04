class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        boolean isZero= false;
        int zeroCount=0;
        for(int num : nums)
        {
            if(num==0)
            {
                zeroCount++;
                continue;
            }
            product = product*num;
        }
        int[] productArr = new int[nums.length];
        if(zeroCount>=2)
        {
            int i=0;
            for(int num : nums)
            {
                  productArr[i]=0;
                  i++;
            }
    
        }
        else if(zeroCount==1)
        {
            int i=0;
            for(int num : nums)
            {
                if(num==0)
                {
                    productArr[i]=product;
                }
                else{
                    productArr[i] = 0;
                }
                
                  i++;
            }
        }
        else{
            
        int index=0;
        for(int num:nums)
        {

            productArr[index] = product/num;
            index++;
        }
        }
        return productArr;
        
    }

}
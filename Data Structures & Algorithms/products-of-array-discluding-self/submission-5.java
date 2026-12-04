class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        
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
        else{
        int i=0;
            for(int num : nums)
            {
                if(zeroCount>0)
                {
                    if(num==0)
                    {
                        productArr[i]=product;
                    }
                    else{
                        productArr[i]=0;
                    }
                    
                }
                else{
                    productArr[i] = product/num;
                }
                  i++;
            }
        }
                    return productArr;
        }

        
    }


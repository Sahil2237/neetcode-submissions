class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        int[] leftSum = new int[nums.length];
        leftSum[0] = 1; //1,2,8,48
        // 1,2,4,6
        for(int i=1;i<nums.length;i++)
        {
            leftSum[i] = leftSum[i-1]*nums[i-1];
        }
        
        int[] rightSum = new int[nums.length];
        rightSum[nums.length-1]=1;
        // 48,48,24,6
        // 1,2,4,6
        for(int j=nums.length-2;j>=0;j--)
        {
            rightSum[j] = rightSum[j+1] * nums[j+1];
        }
        
    
        int[] productArr = new int[nums.length];
        for(int k=0;k<nums.length;k++)
        {

                productArr[k] = leftSum[k] * rightSum[k];
            
            
        }
return productArr; 

        }

        
    }


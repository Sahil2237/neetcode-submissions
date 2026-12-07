class Solution {
    public int trap(int[] height) {
        if(height==null || height.length==0)
        {
            return 0;
        }
        int totalSum=0;
        int l =0;
        int r = height.length-1;
        int leftMax=height[0];
        int rightMax = height[r];

        while(l<r)
        {
            if(leftMax<rightMax)
            {
                l++;
                leftMax = Math.max(leftMax, height[l]);
                totalSum = totalSum + (leftMax-height[l]);
            }
            else{
                r--;
                rightMax = Math.max(rightMax, height[r]);
                totalSum = totalSum + (rightMax-height[r]);
            }

        }
        return totalSum;
        
    }
}

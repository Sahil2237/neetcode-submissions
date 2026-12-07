class Solution {
    public int maxArea(int[] heights) {
        int maxArea=0;
        int start=0;
        int end = heights.length-1;
        while(start<end)
        {
            int first = heights[start];
            int last = heights[end];
            int min=Math.min(first,last);
            int diff = end-start;
            maxArea = Math.max(maxArea,diff*min);
            if(first<=last)
            {
                start++;
                
            }
            else{
                end--;
            }
            
        }
        return maxArea;
        
    }
}

class Solution {
    public int trap(int[] height) {
        if(height==null || height.length==0)
        {
            return 0;
        }
        int totalSum=0;
        Stack<Integer> stack = new Stack();

        for(int i=0;i<height.length;i++)
        {
            while(!stack.isEmpty() && height[i]>= height[stack.peek()])
            {
                int mid = height[stack.pop()];
                if(!stack.isEmpty())
                {
                    int right = height[i];
                    int left  = height[stack.peek()];
                    int h = Math.min(left,right)-mid;
                    int w = i-stack.peek()-1;
                    totalSum= totalSum + h*w;

                }

            }
            stack.push(i);
            
        }
        return totalSum;
        
    }
}

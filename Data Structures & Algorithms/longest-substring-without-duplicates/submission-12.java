class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.equals("")) {
            return 0;
        }
        Map<Character,Integer> map = new HashMap<>();
        int maxCount = 0;
        int left = 0;
        char ch[] = s.toCharArray();
        for(int right=0;right<s.length();right++)
        {
            if(map.containsKey(ch[right]))
            {
                left = Math.max(left, map.get(ch[right])+1);

            }
            map.put(ch[right],right);
            maxCount = Math.max(maxCount, right-left+1);
        }
        return maxCount;
    }
}

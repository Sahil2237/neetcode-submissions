class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.equals("")) {
            return 0;
        }
        Set<Character> set = new HashSet<>();
        int maxCount = 0;
        int left = 0;
        int right = 0;
        char ch[] = s.toCharArray();
        while (right < s.length()) {
            while (set.contains(ch[right])) {
                set.remove(ch[left]);
                left++;
            }
            set.add(ch[right]);
            maxCount = Math.max(maxCount, right - left + 1);
            right++;
        }
        return maxCount;
    }
}

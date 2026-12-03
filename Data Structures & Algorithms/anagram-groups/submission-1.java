class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap();
        for(String str : strs)
        {
            char[] ch = str.toCharArray();
            int[] count = new int[26];
            for(char c : ch)
            {
                count[c-'a']++;
            }
            String sortedStr = Arrays.toString(count);
            map.putIfAbsent(sortedStr,new ArrayList<>());
            map.get(sortedStr).add(str);
        }
        return new ArrayList<>(map.values());

    }
}

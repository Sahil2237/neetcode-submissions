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
            
            if(map.containsKey(sortedStr))
            {
                List<String> listStr = map.get(sortedStr);
                listStr.add(str);
                map.put(sortedStr,listStr);
            }
            else{
                List<String> list = new ArrayList();
                list.add(str);
                map.put(sortedStr,list);
            }
        }
        return new ArrayList<>(map.values());

    }
}

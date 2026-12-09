class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : s1.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int need = map.size();
        
        for(int i=0;i<s2.length();i++)
        {
            Map<Character,Integer> count2= new HashMap<>();
            int cur=0;
            for(int j=i;j<s2.length();j++)
            {
                char c  = s2.charAt(j);
                count2.put(c,count2.getOrDefault(c,0)+1);
                if(map.getOrDefault(c,0)<count2.get(c))
                {
                    break;
                }
                if(map.getOrDefault(c,0)==count2.get(c))
                {
                   cur++; 
                }
                if(cur==need)
                {
                    return true;
                }
                
                
                
            }
        }
        return false;
    }
}

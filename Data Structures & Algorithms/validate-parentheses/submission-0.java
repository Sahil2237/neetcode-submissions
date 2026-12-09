class Solution {
    public boolean isValid(String s) {
        Deque<Character> deque =new ArrayDeque<>();
        Map<Character,Character> map = new HashMap();
        map.put(')','(');
        map.put('}','{');
        map.put(']','[');
        for (char ch : s.toCharArray()) {
            if(map.containsKey(ch))
            {
                if(!deque.isEmpty() && deque.peek()==map.get(ch))
                {
                    deque.pop();
                }
                else{
                    return false;
                }

            }
            else{
                deque.push(ch);
            }
        }
           return deque.isEmpty();
        
    }
}

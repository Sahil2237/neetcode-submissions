class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        System.out.println(s);
        int front =0;
        int end =s.length()-1;
        char[] ch = s.toCharArray();
        while(front < end)
        {
             while(front<end && !Character.isLetterOrDigit(ch[front]))
             {
                front++;
             }
             while(front<end && !Character.isLetterOrDigit(ch[end]))
             {
                end--;
             }

            if(ch[front] != ch[end])
            {
                return false;
            }
                front++;
                end--;
        }
        return true;
        
    }
}

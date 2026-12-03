class Solution {

    public String encode(List<String> strs) {
        if(strs.size()==0)
        {
            return "";
        }
        List<Integer> list = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for(String str : strs)
        {
            list.add(str.length());
        }
        for(int size : list)
        {
            sb.append(size).append(",");
        }
        sb.append("#");
        for(String str : strs)
        {
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        if(str.length()==0)
        {
            return new ArrayList();
        }
        int i=0;
        List<Integer> sizes = new ArrayList<>();
        List<String> res = new ArrayList<>();
        while(str.charAt(i)!='#')
        {
            StringBuilder sb = new StringBuilder();
            while(str.charAt(i)!=',')
            {
                sb.append(str.charAt(i));
                i++;
            }
            sizes.add(Integer.parseInt(sb.toString()));
            i++;
        }
        i++;
        for(int sz : sizes)
        {
           res.add(str.substring(i,i+sz));
           i=i+sz;
        }
        return res;
    }
}

class Solution {
    public boolean find(String s1,String s2)
        {
            int[] arr = new int[26];
            if(s1.length() !=s2.length()) return false;
            for(int i=0;i<s1.length();i++)
            {
                arr[s1.charAt(i) - 'a']+=1; 
                arr[s2.charAt(i) - 'a']-=1;  
            }
            for(int k:arr)
            {
                if(k!=0) return false;
            }
            return true;
        }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        for(int i=0;i<strs.length;i++)
        {
            if(strs[i].equals("#")) continue;
            ArrayList<String> al = new ArrayList<>();
            al.add(strs[i]);
            for(int j=i+1;j<strs.length;j++)
            {
                if(strs[j].equals("#")) continue;
                boolean res = find(strs[i],strs[j]);
                
                if(res==true)
                {
                    al.add(strs[j]);
                    strs[j]="#";
                }
            }
            ans.add(al);
        }
        return ans;
    }
}
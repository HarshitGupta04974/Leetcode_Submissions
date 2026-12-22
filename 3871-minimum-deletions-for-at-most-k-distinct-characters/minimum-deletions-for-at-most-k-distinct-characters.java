class Solution {
    public int minDeletion(String s, int k) {
        int hash[]=new int[26];
        for(int i=0;i<s.length();i++)
        {
            hash[s.charAt(i)-'a']++;
        }
        Arrays.sort(hash);
        int ans=0;
        int dis=0;
        for(int i=0;i<26;i++)
        {
            if(hash[i]>0) dis++;
            
        }
        for(int i=0;i<26;i++)
        {
            if(dis>k)
            {
                if(hash[i]>0)
                {
                ans+=hash[i];
                dis--;
                }
            }
        }
        return ans;
    }
}
class Solution {
    public int firstMatchingIndex(String s) {
        int minInd=Integer.MAX_VALUE;
        int n=s.length();
        int l=0,r=n-1;
        while(l<=r)
        {
            if(s.charAt(l)==s.charAt(r))
            {
                minInd=Math.min(minInd,l);
            }
            l++;
            r--;
        }
        if(minInd==Integer.MAX_VALUE) return -1;
        return minInd;
    }
}
class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        int n = s.length();
        int i = 0;
        while (i < n) {
            char ch = s.charAt(i);
            if (st.length() == 0) {
                st.append(ch);
            } else if (st.length() > 0 && Math.abs(s.charAt(i) - st.charAt(st.length() - 1)) == 1
                    ||
                    (st.charAt(st.length() - 1) == 'a' && ch == 'z') ||
                    (st.charAt(st.length() - 1) == 'z' && ch == 'a')) {
                st.deleteCharAt(st.length() - 1);
            } else {
                st.append(ch);
            }
            i++;
        }

        return st.length() == 0 ? "" : st.toString();
    }
}
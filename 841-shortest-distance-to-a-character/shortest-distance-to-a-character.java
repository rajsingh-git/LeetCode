class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int lp = i;
            int rp = i;
            while (lp >= 0 || rp < n) {
                if (lp >= 0 && s.charAt(lp) == c) {
                    ans[i] = i - lp;
                    break;
                }
                if (rp < n && s.charAt(rp) == c) {
                    ans[i] = rp - i;
                    break;
                }
                lp--;
                rp++;
            }
        }
        return ans;
    }
}
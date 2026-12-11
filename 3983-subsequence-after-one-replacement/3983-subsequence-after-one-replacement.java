class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) return false;
        if (n == 1) return true;
        
        int[] pref = new int[n];
        Arrays.fill(pref, -1);
        int p = 0;
        for (int j = 0; j < m && p < n; j++) {
            if (s.charAt(p) == t.charAt(j)) {
                pref[p] = j;
                p++;
            }
        }
        if (p == n) return true;
        
        int[] suff = new int[n];
        Arrays.fill(suff, -1);
        p = n - 1;
        for (int j = m - 1; j >= 0 && p >= 0; j--) {
            if (s.charAt(p) == t.charAt(j)) {
                suff[p] = j;
                p--;
            }
        }
        
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                if (suff[1] > 0) return true;
            } else if (i == n - 1) {
                if (pref[n - 2] != -1 && pref[n - 2] < m - 1) return true;
            } else {
                if (pref[i - 1] != -1 && suff[i + 1] != -1 && pref[i - 1] + 1 < suff[i + 1]) {
                    return true;
                }
            }
        }
        
        return false;
    }
}
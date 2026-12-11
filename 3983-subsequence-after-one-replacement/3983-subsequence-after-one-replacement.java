class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] prefixEnd = new int[n];
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                prefixEnd[i] = -1;
            } else {
                while (tIdx < m && t.charAt(tIdx) != s.charAt(i - 1)) {
                    tIdx++;
                }
                prefixEnd[i] = (tIdx < m) ? tIdx : m + 1;
                if (tIdx < m) {
                    tIdx++;
                }
            }
        }

        int[] suffixStart = new int[n];
        int rIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1) {
                suffixStart[i] = m;
            } else {
                while (rIdx >= 0 && t.charAt(rIdx) != s.charAt(i + 1)) {
                    rIdx--;
                }
                suffixStart[i] = (rIdx >= 0) ? rIdx : -2;
                if (rIdx >= 0) {
                    rIdx--;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (prefixEnd[i] <= m && suffixStart[i] >= -1) {
                if (suffixStart[i] - prefixEnd[i] >= 2) {
                    return true;
                }
            }
        }

        return false;
    }
}
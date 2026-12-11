
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];
        prefix[0] = -1;
        int j = 0;

        for (int i = 1; i <= n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i - 1)) {
                j++;
            }

            if (j == m) {
                prefix[i] = m + 1;
            } else {
                prefix[i] = j;
                j++;
            }
        }

   
        if (prefix[n] <= m) {
            return true;
        }

        suffix[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                suffix[i] = -1;
            } else {
                suffix[i] = j;
                j--;
            }
        }

        for (int i = 0; i < n; i++) {
            if (prefix[i] + 1 < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}

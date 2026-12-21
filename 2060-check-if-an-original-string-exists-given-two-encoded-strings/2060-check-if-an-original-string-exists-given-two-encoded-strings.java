
class Solution {

    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {

        dp = new Boolean[41][41][2001];

        return solve(s1, s2, 0, 0, 1000);
    }

    private boolean solve(String s1, String s2,
                          int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        boolean ans = false;

        // Read number from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length()
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j, diff + num)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // Read number from s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1, diff - num)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // Match letters when both sides are balanced
        if (diff == 1000) {

            if (i < s1.length() && j < s2.length()
                    && Character.isLetter(s1.charAt(i))
                    && Character.isLetter(s2.charAt(j))
                    && s1.charAt(i) == s2.charAt(j)) {

                ans = solve(s1, s2, i + 1, j + 1, diff);
            }

        }
        // s1 has extra unmatched characters
        else if (diff > 1000) {

            if (j < s2.length()
                    && Character.isLetter(s2.charAt(j))) {

                ans = solve(s1, s2, i, j + 1, diff - 1);
            }

        }
        // s2 has extra unmatched characters
        else {

            if (i < s1.length()
                    && Character.isLetter(s1.charAt(i))) {

                ans = solve(s1, s2, i + 1, j, diff + 1);
            }
        }

        return dp[i][j][diff] = ans;
    }
}

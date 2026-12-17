class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // L[j]: longest arithmetic subarray ending at j
        int[] L = new int[n];
        L[0] = 1;
        for (int j = 1; j < n; j++) {
            L[j] = 2;
            if (j >= 2 && nums[j] - nums[j - 1] == nums[j - 1] - nums[j - 2]) {
                L[j] = L[j - 1] + 1;
            }
        }
        
        int[] R = new int[n];
        R[n - 1] = 1;
        for (int j = n - 2; j >= 0; j--) {
            R[j] = 2;
            if (j + 2 < n && nums[j + 1] - nums[j] == nums[j + 2] - nums[j + 1]) {
                R[j] = R[j + 1] + 1;
            }
        }

        int ans = 1;
        for (int i = 0; i < n; i++) {

            if (i >= 1) ans = Math.max(ans, L[i - 1] + 1);
            if (i <= n - 2) ans = Math.max(ans, R[i + 1] + 1);

            if (i >= 1 && i <= n - 2) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int d = gap / 2;
                    int left = 1;
                    if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) {
                        left = L[i - 1];
                    }
                    int right = 1;
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                        right = R[i + 1];
                    }
                    ans = Math.max(ans, left + 1 + right);
                }
            }
        }

        return Math.min(ans, n);
    }
}
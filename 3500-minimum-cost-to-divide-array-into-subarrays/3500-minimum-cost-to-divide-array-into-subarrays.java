
import java.util.*;
import java.math.BigInteger;

class Solution {

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] p = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        Arrays.fill(prev, INF);
        prev[0] = 0;

        long ans = INF;

        for (int g = 1; g <= n; g++) {

            Arrays.fill(curr, INF);

            long[] m = new long[n + 1];
            long[] b = new long[n + 1];

            int head = 0;
            int tail = 0;

            for (int i = g; i <= n; i++) {

                int j = i - 1;

                if (prev[j] != INF) {

                    long slope = -c[j];
                    long intercept = prev[j];

                    while (tail - head >= 2) {

                        long m1 = m[tail - 2];
                        long m2 = m[tail - 1];
                        long m3 = slope;

                        long b1 = b[tail - 2];
                        long b2 = b[tail - 1];
                        long b3 = intercept;

                        BigInteger left =
                            BigInteger.valueOf(b2 - b1)
                            .multiply(BigInteger.valueOf(m2 - m3));

                        BigInteger right =
                            BigInteger.valueOf(b3 - b2)
                            .multiply(BigInteger.valueOf(m1 - m2));

                        if (left.compareTo(right) >= 0) {
                            tail--;
                        } else {
                            break;
                        }
                    }

                    m[tail] = slope;
                    b[tail] = intercept;
                    tail++;
                }

                long x = p[i] + (long) k * g;

                while (tail - head >= 2) {

                    long val1 = m[head] * x + b[head];
                    long val2 = m[head + 1] * x + b[head + 1];

                    if (val2 <= val1) {
                        head++;
                    } else {
                        break;
                    }
                }

                curr[i] =
                    x * c[i] + m[head] * x + b[head];
            }

            ans = Math.min(ans, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return ans;
    }
}

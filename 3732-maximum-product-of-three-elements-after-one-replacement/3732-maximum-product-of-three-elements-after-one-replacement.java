class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        long p1 = (long) nums[0] * nums[1];
        long p2 = (long) nums[0] * nums[n - 1];
        long p3 = (long) nums[n - 2] * nums[n - 1];

        long minPair = Math.min(p1, Math.min(p2, p3));
        long maxPair = Math.max(p1, Math.max(p2, p3));

        return Math.max(minPair * -100000L,
                        maxPair * 100000L);
    }
}

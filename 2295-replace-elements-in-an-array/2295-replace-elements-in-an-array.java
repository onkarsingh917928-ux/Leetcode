class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        HashMap<Integer,Integer> mpp = new HashMap<>();

        for(int i = 0; i < n; i++) {
            mpp.put(nums[i],i);
        }

        for(int i = 0; i < m; i++) {
            int p = operations[i][0];
            int q = operations[i][1];

            int idx = mpp.get(p);

            nums[idx] = q;
            mpp.remove(p);
            mpp.put(q,idx);
        }


        return nums;


    }
}
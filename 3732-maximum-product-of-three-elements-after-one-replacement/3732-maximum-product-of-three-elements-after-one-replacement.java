class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long m = 100_000L;

        long min1 = nums[0];
        long min2 = nums[1];
        long max2 = nums[n - 2];
        long max1 = nums[n - 1];

        long cand1 = min1 * min2 * m;
        long cand2 = max2 * max1 * m;
        long cand3 = min1 * max1 * (-m);

        return Math.max(cand1, Math.max(cand2, cand3));
    }
}
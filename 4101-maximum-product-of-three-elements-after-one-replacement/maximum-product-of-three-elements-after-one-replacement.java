class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long a = 0, b = 0, prod = 0;
        for (int i = 0; i < n; i++) {
            if (i < 3 || i >= n - 3)
                for (int j = 0; j < n; j++) {
                    if (i == j)
                        continue;
                    if ((j < 3 || j >= n - 3) && Math.abs(nums[i] * nums[j]) > prod) {
                        prod = Math.abs(nums[i] * nums[j]);
                        a = nums[i];
                        b = nums[j];
                    }
                }
        }
        return a * b < 0 ? a * b * (-100000) : a * b * 100000;
    }
}
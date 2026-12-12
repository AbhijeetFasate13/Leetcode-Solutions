class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long a = 0, b = 0, prod = 0;
        for (int i = 0; i < n; i++) {
            if (i < 2 || i >= n - 2)
                for (int j = 0; j < n; j++) {
                    if (i == j)
                        continue;
                    if ((j < 2 || j >= n - 2) && Math.abs(nums[i] * nums[j]) > prod) {
                        prod = Math.abs(nums[i] * nums[j]);
                        a = nums[i];
                        b = nums[j];
                    }
                }
            else
                i = n - 3;
        }
        return a * b < 0 ? a * b * (-100000) : a * b * 100000;
    }
}
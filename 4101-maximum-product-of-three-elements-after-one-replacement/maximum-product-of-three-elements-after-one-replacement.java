class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long a = nums[0], b = nums[1], c = nums[n - 2], d = nums[n - 1];
        long pos1 = Math.abs(a * b), pos2 = Math.abs(a * d), pos3 = Math.abs(c * d);

        if (pos1 > pos2) {
            if (pos1 > pos3) {
                return a * b < 0 ? a * b * -100000 : a * b * 100000;
            } else {
                return c * d < 0 ? c * d * -100000 : c * d * 100000;
            }
        } else {
            if (pos2 > pos3) {
                return a * d < 0 ? a * d * -100000 : a * d * 100000;
            } else {
                return c * d < 0 ? c * d * -100000 : c * d * 100000;
            }
        }
    }
}
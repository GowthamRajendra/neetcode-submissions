class Solution {
    public int subsetXORSum(int[] nums) {
        int xorSum = 0;

        for (int num : nums) xorSum |= num;

        return xorSum << (nums.length - 1);
    }
}
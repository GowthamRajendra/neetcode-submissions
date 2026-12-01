class Solution {
    int xorSum = 0;

    public int subsetXORSum(int[] nums) {
        backtrack(0, nums, new ArrayList<Integer>());

        return xorSum;
    }

    private void backtrack(int i, int[] nums, ArrayList<Integer> sub)
    {
        int s = 0;
        for (int j : sub)
        {
            s ^= j;
        }
        xorSum += s;

        for (int j = i; j < nums.length; j++)
        {
            sub.add(nums[j]);
            backtrack(j + 1, nums, sub);
            sub.remove(sub.size() - 1);
        }
    }
}
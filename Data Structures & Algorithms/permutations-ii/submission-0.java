class Solution {

    private HashSet<List<Integer>> perms = new HashSet<>();

    public List<List<Integer>> permuteUnique(int[] nums) {
        dfs(nums, new ArrayList<Integer>());

        return new ArrayList<>(perms);
    }

    private void dfs(int[] nums, ArrayList<Integer> perm)
    {
        if (perm.size() == nums.length)
        {
            perms.add(new ArrayList<>(perm));

            return;
        }

        for (int i = 0; i < nums.length; i++)
        {
            if (nums[i] != Integer.MIN_VALUE)
            {
                int temp = nums[i];
                perm.add(nums[i]);
                nums[i] = Integer.MIN_VALUE;
                dfs(nums, perm);
                nums[i] = temp;
                perm.remove(perm.size() - 1);
            }
        }

    }
}
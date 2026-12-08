class Solution {

    int[] partition;

    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int i : nums) sum += i;
        
        if (sum % k != 0) return false;

        partition = new int[k];
        Arrays.sort(nums);
        Collections.reverse(Arrays.asList(nums));

        return backtrack(0, sum/k, k, nums);
    }

        private boolean backtrack(int i, int sum, int k, int[] nums)
    {
        if (i == nums.length) return true;
        
        for (int s = 0; s < k; s++)
        {
            if(partition[s] + nums[i] <= sum)
            {
                partition[s] += nums[i];
                if (backtrack(i+1, sum, k, nums)) return true;
                partition[s] -= nums[i];
            }

            if (partition[s] == 0) break;
        }

        return false;
    }
}
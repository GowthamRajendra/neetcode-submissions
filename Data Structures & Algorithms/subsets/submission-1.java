class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> sets = new ArrayList<>();
        sets.add(new ArrayList<>());

        for (int num : nums)
        {
            int s = sets.size();

            // add number to every existing subset
            for (int i = 0; i < s; i++)
            {
                List<Integer> set = new ArrayList<>(sets.get(i));
                set.add(num);
                sets.add(set);
            }
        }

            return sets;
    }
}

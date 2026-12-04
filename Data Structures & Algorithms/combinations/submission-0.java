class Solution {
    List<List<Integer>> combs;

    public List<List<Integer>> combine(int n, int k) {
        combs = new ArrayList<>();
        
        backtrack(1, n, k, new ArrayList<>());

        return combs;
    }

    private void backtrack(int i, int n, int k, List<Integer> comb)
    {
        if (i > n)
        {
            if (k == comb.size())
            {
                combs.add(new ArrayList<>(comb));
            }

            return;
        }

        comb.add(i);
        backtrack(i+1, n, k, comb);

        comb.remove(comb.size()-1);
        backtrack(i+1, n, k, comb);
    }
}
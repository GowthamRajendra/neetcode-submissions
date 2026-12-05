class Solution {
    List<List<Integer>> combs;

    public List<List<Integer>> combine(int n, int k) {
        combs = new ArrayList<>();
        
        backtrack(1, n, k, new ArrayList<>());

        return combs;
    }

    private void backtrack(int i, int n, int k, List<Integer> comb)
    {
        
        if (k == comb.size())
        {
            combs.add(new ArrayList<>(comb));
            return;
        }

        for (int j = i; j <= n; j++)
        {
            comb.add(j);
            backtrack(j+1, n, k, comb);
            comb.remove(comb.size()-1);
        }
    }
}
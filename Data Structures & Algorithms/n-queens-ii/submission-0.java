class Solution {
    HashSet<Integer> cols = new HashSet<>();
    HashSet<Integer> pos = new HashSet<>();
    HashSet<Integer> neg = new HashSet<>();
    int solved = 0;

    public int totalNQueens(int n) {
        
        backtrack(0, n);

        return solved;
    }


    private void backtrack(int r, int n)
    {
        if (r == n)
        {
            solved++;
            return;
        }

        for(int c = 0; c < n; c++)
        {
            if(cols.contains(c) || pos.contains(r+c) || neg.contains(r-c)) continue;
            
            cols.add(c);
            pos.add(r+c);
            neg.add(r-c);

            backtrack(r+1, n);

            cols.remove(c);
            pos.remove(r+c);
            neg.remove(r-c);

        }

    }
}
class Solution {
    int[] square;

    public boolean makesquare(int[] matchsticks) {
        int sum = 0;
        for (int i : matchsticks) sum += i;
        
        if (sum % 4 != 0) return false;

        square = new int[4];
        Arrays.sort(matchsticks);
        Collections.reverse(Arrays.asList(matchsticks));

        return backtrack(0, sum/4, matchsticks);
    }

    private boolean backtrack(int i, int sideLen, int[] matchsticks)
    {
        if (i == matchsticks.length)
        {
            return true;
        }

        for (int s = 0; s < 4; s++)
        {
            if(square[s] + matchsticks[i] <= sideLen)
            {
                square[s] += matchsticks[i];
            
                if (backtrack(i+1, sideLen, matchsticks)) return true;
                square[s] -= matchsticks[i];
            }

            if (square[s] == 0) break;
        }

        return false;
    }
}
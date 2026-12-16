class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] delta = new int[n+1];

        for (int[] person : trust)
        {
            delta[person[0]] -= 1;
            delta[person[1]] += 1;
        }

        for (int i = 1; i <= n; i++)
        {
            if (delta[i] == (n-1)) return i; 
        }
        
        return -1;
    }
}
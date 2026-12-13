class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] indeg = new int[n+1];
        int[] outdeg = new int[n+1];

        for (int[] person : trust)
        {
            outdeg[person[0]] += 1;
            indeg[person[1]] += 1;
        }

        for (int i = 1; i <= n; i++)
        {
            if (outdeg[i] == 0 && indeg[i] == (n-1)) return i; 
        }

        return -1;
    }
}
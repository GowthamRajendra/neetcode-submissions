class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] passDelta = new int[1001];

        for (int[] trip : trips)
        {
            passDelta[trip[1]] += trip[0];
            passDelta[trip[2]] -= trip[0];
        }

        int passengers = 0;
        for (int i = 0; i < 1001; i++)
        {
            passengers += passDelta[i];

            if (passengers > capacity) return false;
        }

        return true;
    }
}
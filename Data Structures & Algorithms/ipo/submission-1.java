class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
         PriorityQueue<Integer> maxProfit = new PriorityQueue<>(Collections.reverseOrder());

        Integer[] idx = new Integer[profits.length];
        
        for (int i = 0; i < profits.length; i++)
        {
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) -> Integer.compare(capital[a], capital[b]));

        int i = 0;
        for (int j = 0; j < k; j++)
        {
            while (i < profits.length && capital[idx[i]] <= w)
            {
                maxProfit.add(profits[idx[i]]);
                i++;
            }

            if (maxProfit.isEmpty()) break;

            w += maxProfit.poll();
        }

        return w;

    }
}
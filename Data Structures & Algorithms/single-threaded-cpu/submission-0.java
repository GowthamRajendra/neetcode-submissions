class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        // preserve order
        for (int i = 0; i < n; i++)
        {
            tasks[i] = new int[] {tasks[i][0], tasks[i][1], i};
        }

        Arrays.sort(tasks, Comparator.comparingInt(t -> t[0]));

        PriorityQueue<int[]> minheap = new PriorityQueue<>((t1, t2) -> {
            if (t1[0] == t2[0]) return Integer.compare(t1[1], t2[1]);
            return Integer.compare(t1[0], t2[0]);
        });

        int time = tasks[0][0];
        int i = 0;

        int j = 0; // for output
        int[] order = new int[n];

        while (i < n || !minheap.isEmpty())
        {
            while (i < n && time >= tasks[i][0])
            {
                minheap.offer(new int[] {tasks[i][1], tasks[i][2]});
                i++;
            }

            if (minheap.isEmpty())
            {
                time = tasks[i][0];
            }
            else 
            {
                int[] t = minheap.poll();
                time += t[0];
                order[j] = t[1];
                j++;
            }
        }

        return order;
    }
}
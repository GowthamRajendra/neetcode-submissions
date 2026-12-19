class Solution {
    public String longestDiverseString(int a, int b, int c) {
       PriorityQueue<int[]> maxheap = new PriorityQueue<>((x, y) -> y[0] - x[0]);
        StringBuilder sb = new StringBuilder();
        
        if (a > 0) maxheap.offer(new int[]{a, 'a'});
        if (b > 0) maxheap.offer(new int[]{b, 'b'});
        if (c > 0) maxheap.offer(new int[]{c, 'c'});

        while (!maxheap.isEmpty())
        {
            int[] curr = maxheap.poll();
            int n = sb.length();

            if (n > 1 && sb.charAt(n-1) == curr[1] && sb.charAt(n-2) == curr[1])
            {
                if (maxheap.isEmpty()) break;
                int[] next = maxheap.poll();
                sb.append((char) next[1]);
                next[0]--;
                if (next[0] > 0) maxheap.offer(next);
                maxheap.offer(curr);
            }
            else 
            {
                sb.append((char) curr[1]);
                curr[0]--;
                if (curr[0] > 0) maxheap.offer(curr);
            }
        }

        return sb.toString();
    }
}
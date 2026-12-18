class Solution {
    public String reorganizeString(String s) {
        int[] freqs = new int[26];

        for (char letter : s.toCharArray()) {
            freqs[letter - 'a']++;
        }

        PriorityQueue<int[]> maxheap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int i = 0; i < 26; i++) 
        {
            if (freqs[i] > 0) 
            {
                maxheap.offer(new int[]{freqs[i], i});
            }
        }
        
        StringBuilder sb = new StringBuilder();

        int[] used = null;
        while (!maxheap.isEmpty() || used != null)
        {
            if (used != null && maxheap.isEmpty()) return "";

            int[] curr = maxheap.poll();
            sb.append((char) (curr[1] + 'a'));
            curr[0]--;

            if (used != null)
            {
                maxheap.offer(used);
                used = null;
            }

            if (curr[0] > 0) used = curr;
        }

        return sb.toString();
    }
}
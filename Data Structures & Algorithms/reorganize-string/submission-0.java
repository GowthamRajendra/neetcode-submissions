class Solution {
    public String reorganizeString(String s) {
        HashMap<Character, Integer> freqs = new HashMap<>();

        for (int i = 0; i < s.length(); i++)
        {
            char letter = s.charAt(i);
            freqs.put(letter, freqs.getOrDefault(letter, 0) + 1);

            if (freqs.get(letter) > (s.length()+1)/2) return "";
        }

        PriorityQueue<Pair<Character, Integer>> maxheap = new PriorityQueue<>((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        for (Map.Entry<Character, Integer> set : freqs.entrySet()) 
        {
            maxheap.offer(new Pair<Character, Integer>(set.getKey(), set.getValue()));
        }
        
        StringBuilder sb = new StringBuilder();

        Pair<Character, Integer> used = null;
        while (!maxheap.isEmpty() || used != null)
        {
            if (used != null && maxheap.isEmpty()) return "";

            Pair<Character, Integer> curr = maxheap.poll();
            sb.append(curr.getKey());
            curr = new Pair<>(curr.getKey(), curr.getValue()-1);

            if (used != null)
            {
                maxheap.offer(used);
                used = null;
            }

            if (curr.getValue() > 0) used = curr;
        }

        return sb.toString();
    }
}
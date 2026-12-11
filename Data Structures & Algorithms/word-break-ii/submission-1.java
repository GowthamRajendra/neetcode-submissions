class Solution {
    HashSet<String> words;
    HashMap<Integer, List<String>> memo;

    public List<String> wordBreak(String s, List<String> wordDict) {
        words = new HashSet<>(wordDict);
        memo = new HashMap<>();

        return backtrack(0, s);
    }

    private List<String> backtrack(int i, String s)
    {
        if (i == s.length())
        {
            List<String> empty = new ArrayList<String>();
            empty.add("");
            return empty;
        }

        if (memo.containsKey(i)) return memo.get(i);

        List<String> sentences = new ArrayList<>();

        for (int j = i; j < s.length(); j++)
        {
            String word = s.substring(i, j+1);
            if (words.contains(word))
            {
                List<String> strs = backtrack(j+1, s);

                for (String str : strs)
                {
                    String sentence = word;

                    if (!str.isEmpty()) sentence += " " + str;

                    sentences.add(sentence);
                }
            }
        }

        memo.put(i, sentences);
        return sentences;
    }

}
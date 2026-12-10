class Solution {
    List<String> sentences;
    HashSet<String> words;

    public List<String> wordBreak(String s, List<String> wordDict) {
        sentences = new ArrayList<>();
        words = new HashSet<>(wordDict);

        backtrack(0, new ArrayList<String>(), s);

        return sentences;
    }


    private void backtrack(int i, List<String> sentence, String s)
    {
        if (i == s.length())
        {
            sentences.add(String.join(" ", sentence));
            return;
        }


        for (int j = i; j < s.length(); j++)
        {
            String word = s.substring(i, j+1);
            if (words.contains(word))
            {
                sentence.add(word);
                backtrack(j+1, sentence, s);
                sentence.remove(sentence.size() - 1);
            }
        }
    }
}
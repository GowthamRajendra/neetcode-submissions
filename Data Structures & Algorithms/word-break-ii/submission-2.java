class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        HashSet<String> words = new HashSet<>(wordDict);
        List<String>[] dp = new ArrayList[s.length() + 1];

        for(int i = 0; i < dp.length; i++)
        {
            dp[i] = new ArrayList<>();
        }
        dp[0].add("");

        for (int i = 1; i <= s.length(); i++)
        {
            for (int j = 0; j < i; j++)
            {
                String word = s.substring(j, i);
                if (words.contains(word))
                {
                    for (String sentence : dp[j])
                    {
                        dp[i].add((sentence + " " + s.substring(j,i)).trim());
                    }
                }
                
            }
        }

        return dp[s.length()];
    }
}
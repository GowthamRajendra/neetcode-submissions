class TrieNode 
{
    TrieNode[] children;
    boolean isWord;

    TrieNode()
    {
        children = new TrieNode[26];
        isWord = false;
    }
}

class Trie
{
    TrieNode root;

    Trie(String[] words)
    {
        root = new TrieNode();
        for (String word : words)
        {   
            TrieNode curr = root;

            for (char c : word.toCharArray())
            {
                if (curr.children[c - 'a'] == null)
                {
                    curr.children[c - 'a'] = new TrieNode();
                }
                curr = curr.children[c- 'a'];
            }

            curr.isWord = true;
        }
    }
}

class Solution {
    public int minExtraChar(String s, String[] dictionary) {

        TrieNode trie = new Trie(dictionary).root;
    
        int[] dp = new int[s.length()+1];
        Arrays.fill(dp, -1);
        dp[s.length()] = 0;

        for(int i = s.length() - 1; i >= 0; i--)
        {
            dp[i] = 1 + dp[i+1];
            TrieNode curr = trie;

            for (int j = i; j < s.length(); j++)
            {
                if (curr.children[s.charAt(j) - 'a'] == null) break;
            
                curr = curr.children[s.charAt(j) - 'a'];

                if (curr.isWord)
                {
                    dp[i] = Math.min(dp[i], dp[j+1]);
                }
            }
        }

        return dp[0];
    }
}
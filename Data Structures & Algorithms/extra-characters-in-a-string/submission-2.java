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
        int[] memo;

        public int minExtraChar(String s, String[] dictionary) {
        
        TrieNode trie = new Trie(dictionary).root;
        
        memo = new int[s.length()+1];
        Arrays.fill(memo, -1);
        memo[s.length()] = 0;

        return dfs(0, s, trie);
    }


    private int dfs(int i, String s, TrieNode root)
    {
        if (memo[i] != -1) return memo[i];

        int leftover = 1 + dfs(i+1, s, root); // skip

        TrieNode curr = root;
        for (int j = i; j < s.length(); j++)
        {
            if (curr.children[s.charAt(j) - 'a'] == null) break;
            
            curr = curr.children[s.charAt(j) - 'a'];

            if (curr.isWord)
            {
                leftover = Math.min(leftover, dfs(j+1,s, curr));
            }
        }

        memo[i] = leftover;

        return leftover;
    }
}
package NavvisPractice;

class TrieIICountWordEqualsTo {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int countPrefix = 0;
        int countWordEnd = 0;

        public TrieNode() {
            children = new TrieNode[26];
        }

        boolean containsKey(char ch) {
            return children[ch - 'a'] != null;
        }

        TrieNode get(char ch) {
            return children[ch - 'a'];
        }

        void put(TrieNode node, char ch) {
            children[ch - 'a'] = node;
        }

        void increaseEndCount() {
            countWordEnd++;
        }

        void increasePrefixCount() {
            countPrefix++;
        }

        void decreasePrefixCount() {
            countPrefix--;
        }

        void decreaseEndCount() {
            countWordEnd--;
        }

        int getCountPrefix() {
            return countPrefix;
        }

        int getCountWordEnd() {
            return countWordEnd;
        }
    }


    TrieNode root;

    public TrieIICountWordEqualsTo() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++) {

            if (!node.containsKey(word.charAt(i))) {
                node.put(new TrieNode(), word.charAt(i));
            }
            node = node.get(word.charAt(i));
            node.increasePrefixCount();
        }
        node.increaseEndCount();
    }

    public int countWordsEqualTo(String word) {
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++) {
            if (node.containsKey(word.charAt(i))) {
                node = node.get(word.charAt(i));
            } else {
                return 0;
            }
        }
        return node.getCountWordEnd();
    }

    public int countStartWith(String prefix) {
        TrieNode node = root;
        for (int i = 0; i < prefix.length(); i++) {
            if (node.containsKey(prefix.charAt(i))) {
                node = node.get(prefix.charAt(i));
            } else {
                return 0;
            }
        }
        return node.getCountPrefix();
    }

    //if we assume word exist other wise see anothe rimpl
    public void erase(String word) {
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++) {
            if (node.containsKey(word.charAt(i))) {
                node = node.get(word.charAt(i));
                node.decreasePrefixCount();
            } else {
                return;
            }
        }
        node.decreaseEndCount();
    }

    //what if we want to erase the word the is exist 100%
    public void eraseWithSureWordExist(String word) {
        TrieNode node = root;

        // First check whether the complete word exists
        for (int i = 0; i < word.length(); i++) {
            if (!node.containsKey(word.charAt(i))) {
                return;
            }
            node = node.get(word.charAt(i));
        }

        if (node.getCountWordEnd() == 0) {
            return;
        }

        // Decrease word-ending count
        node.decreaseEndCount();

        // Decrease prefix counts
        node = root;
        for (int i = 0; i < word.length(); i++) {
            node = node.get(word.charAt(i));
            node.decreasePrefixCount();
        }
    }

}
/*
Let N be the length of the word or prefix.

Operation

Time complexity

Insert

O(N)

Count words equal to

O(N)

Count starts with

O(N)

Erase

O(N)

Space complexity: O(26 × number of trie nodes) in your array-based implementation.
 */

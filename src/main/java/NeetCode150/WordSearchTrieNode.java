package NavvisPractice;


public class WordSearchTrieNode {
    private TriesNodePrefix root;

    public WordSearchTrieNode() {
        root = new TriesNodePrefix();
    }

    private void insert(String word) {
        TriesNodePrefix node = root;

        for (int i = 0; i < word.length(); i++) {
            if (!node.containsKey(word.charAt(i))) {
                node.put(word.charAt(i), new TriesNodePrefix());
            }
            node = node.get(word.charAt(i));
        }
        node.setWordEnd();
    }

    private TriesNodePrefix searchPrefix(String prefix) {
        TriesNodePrefix node = root;
        for (int i = 0; i < prefix.length(); i++) {
            if (node.containsKey(prefix.charAt(i))) {
                node = node.get(prefix.charAt(i));
            } else {
                return null;
            }
        }
        return node;
    }

    public boolean search(String word) {
        TriesNodePrefix node = searchPrefix(word);
        return node != null && node.isWordEnd();
    }

    private boolean startsWith(String prefix) {
        TriesNodePrefix node = searchPrefix(prefix);
        return node != null;
    }
}

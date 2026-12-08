package NavvisPractice;

public class TriesNodePrefix {

    private boolean isEndOfWord;
    private TriesNodePrefix[] node;
    private final int ALPHABET_SIZE = 26;

    TriesNodePrefix() {
        node = new TriesNodePrefix[ALPHABET_SIZE];
    }

    public boolean isWordEnd() {
        return isEndOfWord;
    }

    public boolean containsKey(Character c) {
        return node[c - 'a'] != null;
    }

    public TriesNodePrefix get(Character c) {
        return node[c - 'a'];
    }

    public void put(Character c, TriesNodePrefix node) {
        this.node[c - 'a'] = node;
    }

    public void setWordEnd() {
        this.isEndOfWord = true;
    }
}

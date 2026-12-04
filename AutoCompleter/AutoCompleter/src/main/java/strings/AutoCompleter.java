package strings;


/**
 * The AutoCompleter class implements a trie data structure to provide auto-completion functionality.
 * It uses a Node class to represent each node in the trie, where each node can have up to 26 children
 * (one for each lowercase letter). The trie is constructed from a given dictionary of words,
 * and the autoComplete method can be used to find the first word in the dictionary that starts with a given prefix.
 *
 * Example:
 *     // Initialize AutoCompleter with a dictionary
 *     String[] dictionary = {"bifold", "bind","cat", "car", "dot", "dog", "bike", "bill",  };
 *     AutoCompleter completer = new AutoCompleter(dictionary);
 *
 *     // Auto-complete examples
 *     System.out.println(completer.complete("ca")); // Output: "car" since it competes with cat but is lexicographically smaller
 *     System.out.println(completer.complete("do")); // Output: "dog" since it competes with dot but is lexicographically smaller
 *     System.out.println(completer.complete("bi")); // Output: "bike" since it competes bill and bind but is lexicographically smaller (bifold is lexicographically smaller but longer)
 *
 */
public class AutoCompleter {
    private static final int R = 26;
    private Node root = new Node();

    /**
     * Represents a single node in the trie. Each node contains an array of child nodes
     * (one for each letter of the alphabet) and a flag is_key indicating if it represents the end of a word.
     */
    private static class Node {
        int index = 0;
        Node parent = null;
        boolean isKey = false;
        private Node[] next = new Node[R];
    }

    /**
     * Converts a lowercase letter to an index in the range 0-25.
     *
     * @param c the character to convert
     * @return the corresponding index
     */
    private static int charToIndex(char c) {
        return ((int) c) - 97;
    }

    /**
     * Converts an index in the range 0-25 to a lowercase letter.
     *
     * @param i the index to convert
     * @return the corresponding character
     */
    private static char indexToChar(int i) {
        return (char) (i + 97);
    }

    public AutoCompleter(String[] dictionary) {
        for (String word : dictionary) {
            this.insert(word);
        }
    }

    /**
     * Inserts a word into the trie by calling a recursive helper method.
     *
     * @param word the word to insert into the trie
     */
    private void insert(String word) {
        this.root = insert(root, word, 0);
    }

    /**
     * Recursive helper method that inserts characters of a word into the trie.
     *
     * @param node the current node in the trie
     * @param word the word to insert
     * @param d    the current depth (or index) in the word being processed
     * @return the updated node after insertion
     */
    private Node insert(Node node, String word, int d) {
        if (node == null) {
            node = new Node();
        }
        if (d == word.length()) {
            node.isKey = true;
            return node;
        }
        char c = word.charAt(d);
        idx = charToIndex(c);
        node.index = idx;
        node.next[idx] = insert(node.next[idx], word, d+1);
        return node;
    }

    private Node getLastNode(String prefix){
        Node node = this.root;
        Node next_node;
        int i = 0;
        while (i < prefix.length()){
            if (node == null)
                return null;
            next_node = node.next[charToIndex(prefix.charAt(i))];
            next_node.parent = node;
            node = next_node;
            i++;
        }
        return node;
    }


    /**
     * Returns the shortest (number of letters) word in the dictionary
     * that starts with the given prefix.
     * In case of ties, the lexicographically smallest word is returned.
     *
     * Hint: Use a queue to perform a breadth-first search starting from the last node of the prefix.
     * If you don't know what a breadth-first search is,
     * you can look it here https://en.wikipedia.org/wiki/Breadth-first_search
     *
     * @param prefix the prefix to search for
     * @return the shortest word in the dictionary that starts with the prefix, or null if no such word is found.
     *         in case of ties, the lexicographically smallest word is returned.
     */
    public String complete(String prefix) {
        Deque<Node> q = ArrayDeque<>();
        Node lastNode = getLastNode(prefix);
        StringBuilder sb = new StringBuilder();
        if (lastNode == null)
            return sb.toString(); //empty string
        for (int i = 0; i < 26; i ++) {
            if (lastNode.next[i] != null){
                lastNode.next[i].parent = lastNode;
                q.add(lastNode.next[i]);
            }
        }
        while (!q.isEmpty()){
            Node cur = q.poll();
            if (cur == null)
                continue;
            if (cur.isKey){
                while (cur.parent != null){
                    cur = cur.parent;
                    sub.append(indexToChar(cur.index));
                }
                for (int i = prefix.length() - 1; i >= 0; i--){
                    sb.append(prefix.charAt(i));
                }
                return sb.reverse().toString();
            };
            for (int i = 0; i < 26; i++){
                if (cur.next[i] != null){
                    cur.next[i].parent = cur;
                    q.add(cur.next[i]);
                }
            }
        }
        return sb.toString();
    }
}

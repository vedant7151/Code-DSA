import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEndOfWord;
}

class Trie {
    private final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    // 1) Insert word into Trie
    public void insert(String word) {
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            current = current.children.computeIfAbsent(ch, c -> new TrieNode());
        }
        current.isEndOfWord = true;
    }

    // 2) Display all words in Trie
    public void display() {
        displayHelper(root, "");
    }

    private void displayHelper(TrieNode node, String prefix) {
        if (node.isEndOfWord) {
            System.out.println(prefix);
        }
        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            displayHelper(entry.getValue(), prefix + entry.getKey());
        }
    }

    // 3) Delete a word from Trie
    public boolean delete(String word) {
        return deleteHelper(root, word, 0);
    }

    private boolean deleteHelper(TrieNode current, String word, int index) {
        if (index == word.length()) {
            if (!current.isEndOfWord) {
                return false; // word not found
            }
            current.isEndOfWord = false;
            return current.children.isEmpty(); // if no children, node can be deleted
        }

        char ch = word.charAt(index);
        TrieNode node = current.children.get(ch);
        if (node == null) {
            return false; // word not found
        }

        boolean shouldDeleteCurrentNode = deleteHelper(node, word, index + 1);

        if (shouldDeleteCurrentNode) {
            current.children.remove(ch);
            return current.children.isEmpty() && !current.isEndOfWord;
        }

        return false;
    }
}

public class TrieDemo {
    public static void main(String[] args) {
        Trie trie = new Trie();

        // Insert words
        System.out.println("Inserting words : car,care,cat,bat");
        trie.insert("car");
        trie.insert("care");
        trie.insert("cat");
        trie.insert("bat");

        System.out.println("Words in Trie:");
        trie.display();

        // Delete a word
        System.out.println("\nDeleting 'care'...");
        trie.delete("care");

        System.out.println("\nWords in Trie after deletion:");
        trie.display();
    }
}

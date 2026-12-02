import java.util.*;

class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        // Step 1: Shuru mein har index khud ka leader (parent) hai
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Saare pairs ko connect (Union) karo
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Step 3: Har group (leader) ke under uske saare characters store karo
        // PriorityQueue (Min-Heap) use karne se characters automatically A-to-Z sort rahenge!
        Map<Integer, PriorityQueue<Character>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // Step 4: Index 0 se n-1 tak jao aur har index ke group se sabse chhota letter nikal ke lagao
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            result.append(groups.get(root).poll());
        }

        return result.toString();
    }

    // Leader (root parent) dhundhne ka function (with Path Compression)
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Seedha top leader se jod do (fast lookup ke liye)
        }
        return parent[x];
    }

    // Do indices ke groups ko merge karne ka function
    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA != rootB) {
            parent[rootB] = rootA; // Ek leader ko doosre ka boss bana do
        }
    }
}
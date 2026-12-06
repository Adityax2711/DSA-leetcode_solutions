class Solution {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> netDegree = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
            netDegree.put(p[0], netDegree.getOrDefault(p[0], 0) + 1);  
            netDegree.put(p[1], netDegree.getOrDefault(p[1], 0) - 1); 
        }

      
        int start = pairs[0][0];
        for (int node : netDegree.keySet()) {
            if (netDegree.get(node) == 1) {
                start = node;
                break;
            }
        }
        dfs(start);
        Collections.reverse(path);
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i] = new int[]{path.get(i), path.get(i + 1)};
        }
        return ans;
    }

    private void dfs(int curr) {
        List<Integer> neighbors = graph.get(curr);
        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.remove(neighbors.size() - 1); // Pop f
            dfs(next);
        }
        path.add(curr);
    }
}
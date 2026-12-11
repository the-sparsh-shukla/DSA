class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0), b = equations.get(i).get(1);
            graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, values[i]);
            graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, 1.0 / values[i]);
        }
        double[] ans = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String s = queries.get(i).get(0), t = queries.get(i).get(1);
            if (!graph.containsKey(s) || !graph.containsKey(t)) { ans[i] = -1.0; continue; }
            ans[i] = dfs(s, t, graph, new HashSet<>());
        }
        return ans;
    }
    private double dfs(String cur, String target, Map<String, Map<String, Double>> graph, Set<String> vis) {
        if (cur.equals(target)) return 1.0;
        vis.add(cur);
        for (Map.Entry<String, Double> e : graph.getOrDefault(cur, Collections.emptyMap()).entrySet()) {
            if (!vis.contains(e.getKey())) {
                double sub = dfs(e.getKey(), target, graph, vis);
                if (sub != -1.0) return sub * e.getValue();
            }
        }
        return -1.0;
    }
}

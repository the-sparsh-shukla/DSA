class Solution {
    public int minReorder(int n, int[][] connections) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] c : connections) {
            adj.get(c[0]).add(new int[]{c[1], 1});
            adj.get(c[1]).add(new int[]{c[0], 0});
        }
        int cnt = 0;
        boolean[] vis = new boolean[n];
        Stack<Integer> st = new Stack<>();
        st.push(0); vis[0] = true;
        while (!st.isEmpty()) {
            int u = st.pop();
            for (int[] e : adj.get(u)) {
                if (!vis[e[0]]) { vis[e[0]] = true; cnt += e[1]; st.push(e[0]); }
            }
        }
        return cnt;
    }
}

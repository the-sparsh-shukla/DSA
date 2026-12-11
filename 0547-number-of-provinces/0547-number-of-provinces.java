class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] vis = new boolean[n];
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                cnt++;
                Stack<Integer> st = new Stack<>();
                st.push(i); vis[i] = true;
                while (!st.isEmpty()) {
                    int u = st.pop();
                    for (int v = 0; v < n; v++) if (isConnected[u][v] == 1 && !vis[v]) { vis[v] = true; st.push(v); }
                }
            }
        }
        return cnt;
    }
}

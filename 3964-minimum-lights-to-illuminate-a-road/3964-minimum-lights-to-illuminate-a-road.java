class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }
        boolean[] covered = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            covered[i] = cur > 0;
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (covered[i]) continue;
            int j = Math.min(i + 1, n - 1);
            ans++;
            int l = Math.max(0, j - 1);
            int r = Math.min(n - 1, j + 1);
            for (int k = l; k <= r; k++) covered[k] = true;
        }
        return ans;
    }
}

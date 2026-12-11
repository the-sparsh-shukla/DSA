class Solution {
    public int largestAltitude(int[] gain) {
        int cur = 0, mx = 0;
        for (int g : gain) { cur += g; mx = Math.max(mx, cur); }
        return mx;
    }
}

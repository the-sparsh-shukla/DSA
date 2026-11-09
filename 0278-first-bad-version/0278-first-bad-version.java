class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1, r = n, ans = n;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (isBadVersion(m)) { ans = m; r = m - 1; }
            else l = m + 1;
        }
        return ans;
    }
}

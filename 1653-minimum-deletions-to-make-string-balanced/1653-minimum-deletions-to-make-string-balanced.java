class Solution {
    public int minimumDeletions(String s) {
        int b = 0, del = 0;
        for (char c : s.toCharArray()) {
            if (c == 'b') b++;
            else if (b > 0) { del++; b--; }
        }
        return del;
    }
}

class Solution {
    public boolean isStrictlyPalindromic(int n) {
        String s = String.valueOf(n);
        return s.equals(new StringBuilder(s).reverse().toString());
    }
}

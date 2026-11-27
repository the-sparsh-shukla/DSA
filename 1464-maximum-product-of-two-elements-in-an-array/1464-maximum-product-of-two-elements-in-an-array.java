class Solution {
    public int maxProduct(int[] arr) {
        int f1 = Integer.MIN_VALUE, f2 = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x > f1) { f2 = f1; f1 = x; }
            else if (x > f2) f2 = x;
        }
        return f1 * f2;
    }
}

class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> freq = new HashMap<>();
        int best = 0, l = 0;
        for (int r = 0; r < fruits.length; r++) {
            freq.put(fruits[r], freq.getOrDefault(fruits[r], 0) + 1);
            while (freq.size() > 2) {
                int c = freq.get(fruits[l]);
                if (c == 1) freq.remove(fruits[l]); else freq.put(fruits[l], c - 1);
                l++;
            }
            best = Math.max(best, r - l + 1);
        }
        return best;
    }
}

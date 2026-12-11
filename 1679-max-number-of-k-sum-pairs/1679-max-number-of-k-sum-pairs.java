class Solution {
    public int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int ops = 0;
        for (int n : nums) {
            int need = k - n;
            if (map.getOrDefault(need, 0) > 0) { ops++; map.put(need, map.get(need) - 1); }
            else map.put(n, map.getOrDefault(n, 0) + 1);
        }
        return ops;
    }
}

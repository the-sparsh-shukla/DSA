class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        PriorityQueue<Integer> left = new PriorityQueue<>(), right = new PriorityQueue<>();
        int l = 0, r = costs.length - 1;
        long total = 0;
        for (int i = 0; i < k; i++) {
            while (left.size() < candidates && l <= r) left.offer(costs[l++]);
            while (right.size() < candidates && l <= r) right.offer(costs[r--]);
            int leftMin = left.isEmpty() ? Integer.MAX_VALUE : left.peek();
            int rightMin = right.isEmpty() ? Integer.MAX_VALUE : right.peek();
            if (leftMin <= rightMin) { total += left.poll(); }
            else { total += right.poll(); }
        }
        return total;
    }
}

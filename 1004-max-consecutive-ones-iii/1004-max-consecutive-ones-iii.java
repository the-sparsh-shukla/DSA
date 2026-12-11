class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, zeros = 0, mx = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeros++;
            while (zeros > k) { if (nums[left] == 0) zeros--; left++; }
            mx = Math.max(mx, right - left + 1);
        }
        return mx;
    }
}

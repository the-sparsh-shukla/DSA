class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> res = new ArrayList<>();
        if (nums.length == 0) return res;
        int start = nums[0], prev = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] - prev != 1) {
                res.add(start == prev ? String.valueOf(start) : start + "->" + prev);
                start = nums[i];
            }
            prev = nums[i];
        }
        res.add(start == prev ? String.valueOf(start) : start + "->" + prev);
        return res;
    }
}

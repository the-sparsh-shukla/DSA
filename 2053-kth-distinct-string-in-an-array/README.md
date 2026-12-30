<h2><a href="https://leetcode.com/problems/kth-distinct-string-in-an-array/">2053. Kth Distinct String in an Array</a></h2>
<h3>Easy</h3>

<p>Daily Challenge solution (30 Dec 2026), mirrored from the <code>leetcode-daily-challenge</code> repo. Given an array of strings and <code>k</code>, return the <code>k</code>-th distinct string in the array — the first string in order that appears exactly once, counting only such strings. Return an empty string if there are fewer than <code>k</code>.</p>

<p><strong>Approach:</strong> Count the frequency of every string with a hash map, then scan the array in order counting strings whose frequency is exactly 1, returning the <code>k</code>-th one encountered.</p>

<p><strong>Complexity:</strong> O(n) average time and O(n) space.</p>

<h2><a href="https://leetcode.com/problems/arranging-coins/">441. Arranging Coins</a></h2>
<h3>Easy</h3>

You have `n` coins and want to build a staircase with `k` rows. In the `i`th row there are exactly `i` coins. The last row of the staircase may be incomplete.

Given the integer `n`, return the maximum number of complete rows you can form.

<p><strong>Example 1:</strong></p>
<pre><strong>Input:</strong> n = 5
<strong>Output:</strong> 2
<strong>Explanation:</strong> Because the 3rd row is incomplete, we cannot form a complete staircase with 3 rows.</pre>

<p><strong>Example 2:</strong></p>
<pre><strong>Input:</strong> n = 8
<strong>Output:</strong> 3
<strong>Explanation:</strong> Because the 4th row is incomplete, we cannot form a complete staircase with 4 rows.</pre>

<p><strong>Constraints:</strong></p>
<ul>
	<li><code>1 &lt;= n &lt;= 2<sup>31</sup> - 1</code></li>
</ul>

<p><strong>Approach:</strong> Binary search the answer. For a candidate `mid`, the first `mid` rows need `mid * (mid + 1) / 2` coins. If that sum equals `n`, return `mid`; if it is less, record `mid` as the answer and search higher; otherwise search lower. Long arithmetic avoids overflow for large `n`.</p>

<p><strong>Complexity:</strong> O(log n) time and O(1) space.</p>

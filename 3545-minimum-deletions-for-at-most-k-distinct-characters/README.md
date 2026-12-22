<h2><a href="https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/">3545. Minimum Deletions for At Most K Distinct Characters</a></h2>
<h3>Easy</h3>

Given a lowercase string <code>s</code> and an integer <code>k</code>, return the minimum number of characters to delete so that at most <code>k</code> distinct characters remain.

<p><strong>Example 1:</strong></p>
<pre><strong>Input:</strong> s = "abc", k = 2
<strong>Output:</strong> 1</pre>

<p><strong>Example 2:</strong></p>
<pre><strong>Input:</strong> s = "aabb", k = 2
<strong>Output:</strong> 0</pre>

<p><strong>Example 3:</strong></p>
<pre><strong>Input:</strong> s = "yyyzz", k = 1
<strong>Output:</strong> 2</pre>

<p><strong>Approach:</strong> Count each character, sort the nonzero frequencies, and remove the least frequent characters until only <code>k</code> distinct characters remain.</p>

<p><strong>Complexity:</strong> O(n + 26 log 26) time and O(26) space.</p>

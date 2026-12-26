<h2><a href="https://leetcode.com/problems/repeated-substring-pattern/">459. Repeated Substring Pattern</a></h2>
<h3>Easy</h3>

Given a string `s`, check if it can be constructed by taking a substring of it and appending multiple copies of the substring together.

<p><strong>Example 1:</strong></p>
<pre><strong>Input:</strong> s = "abab"
<strong>Output:</strong> true
<strong>Explanation:</strong> It is the substring "ab" twice.</pre>

<p><strong>Example 2:</strong></p>
<pre><strong>Input:</strong> s = "aba"
<strong>Output:</strong> false</pre>

<p><strong>Example 3:</strong></p>
<pre><strong>Input:</strong> s = "abcabcabcabc"
<strong>Output:</strong> true
<strong>Explanation:</strong> It is the substring "abc" four times or the substring "abcabc" twice.</pre>

<p><strong>Constraints:</strong></p>
<ul>
	<li><code>1 &lt;= s.length &lt;= 10<sup>4</sup></code></li>
	<li><code>s</code> consists of lowercase English letters.</li>
</ul>

<p><strong>Approach:</strong> Try every prefix length that divides the string length. Build the candidate by repeating that prefix enough times to reach the full length, and check whether it equals the original string. If any divisor-length prefix works, the string is a repetition of that substring.</p>

<p><strong>Complexity:</strong> O(n<sup>2</sup>) time in the worst case and O(n) space for the constructed candidate.</p>

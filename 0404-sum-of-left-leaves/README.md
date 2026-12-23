<h2><a href="https://leetcode.com/problems/sum-of-left-leaves/">404. Sum of Left Leaves</a></h2>
<h3>Easy</h3>

Given the root of a binary tree, return the sum of all left leaves.

A leaf is a node with no children. A left leaf is a leaf that is the left child of another node.

<p><strong>Example 1:</strong></p>
<pre><strong>Input:</strong> root = [3,9,20,null,null,15,7]
<strong>Output:</strong> 24</pre>

<p><strong>Example 2:</strong></p>
<pre><strong>Input:</strong> root = [1]
<strong>Output:</strong> 0</pre>

<p><strong>Constraints:</strong></p>
<ul>
	<li>The number of nodes in the tree is in the range [1, 1000].</li>
	<li>-1000 &lt;= Node.val &lt;= 1000</li>
</ul>

<p><strong>Approach:</strong> Traverse the tree, and whenever a node has a left child that is a leaf, add that child's value. Recurse on both subtrees.</p>

<p><strong>Complexity:</strong> O(n) time and O(h) space, where h is the height of the tree.</p>

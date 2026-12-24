<h2><a href="https://leetcode.com/problems/final-value-of-variable-after-performing-operations/">2011. Final Value of Variable After Performing Operations</a></h2>
<h3>Easy</h3>

There is a programming language with only four operations and one variable X:

++X and X++ increments the value of the variable X by 1.

--X and X-- decrements the value of the variable X by 1.

Initially, the value of X is 0. Given an array of strings operations containing a list of operations, return the final value of X after performing all the operations.

<p><strong>Example 1:</strong></p>
<pre><strong>Input:</strong> operations = ["--X","X++","X++"]
<strong>Output:</strong> 1</pre>

<p><strong>Example 2:</strong></p>
<pre><strong>Input:</strong> operations = ["++X","++X","X++"]
<strong>Output:</strong> 3</pre>

<p><strong>Example 3:</strong></p>
<pre><strong>Input:</strong> operations = ["X++","++X","--X","X--"]
<strong>Output:</strong> 0</pre>

<p><strong>Constraints:</strong></p>
<ul>
	<li>The number of operations is in the range [1, 100].</li>
	<li>operations[i] will be either "++X", "X++", "--X", or "X--".</li>
</ul>

<p><strong>Approach:</strong> Start with X = 0. For each operation, increment X when it contains "++" ("++X" or "X++") and decrement otherwise ("--X" or "X--"). Return the final X.</p>

<p><strong>Complexity:</strong> O(n) time and O(1) space, where n is the number of operations.</p>

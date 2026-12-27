<h2><a href="https://leetcode.com/problems/island-perimeter/">463. Island Perimeter</a></h2>
<h3>Easy</h3>

You are given `row x col` grid representing a map where `grid[i][j] = 1` represents land and `grid[i][j] = 0` represents water.

Grid cells are connected horizontally/vertically (not diagonally). The grid is completely surrounded by water, and there is exactly one island (i.e., one or more connected land cells). The island doesn't have "lakes", meaning the water inside isn't connected to the water around the island. One cell is a square with side length 1. The grid is rectangular, width and height don't exceed 100. Determine the perimeter of the island.

<p><strong>Example 1:</strong></p>
<pre><strong>Input:</strong> grid = [[0,1,0,0],[1,1,1,0],[0,1,0,0],[1,1,0,0]]
<strong>Output:</strong> 16
<strong>Explanation:</strong> The perimeter is the 16 yellow stripes in the image above.</pre>

<p><strong>Example 2:</strong></p>
<pre><strong>Input:</strong> grid = [[1]]
<strong>Output:</strong> 4</pre>

<p><strong>Example 3:</strong></p>
<pre><strong>Input:</strong> grid = [[1,0]]
<strong>Output:</strong> 4</pre>

<p><strong>Constraints:</strong></p>
<ul>
	<li><code>row == grid.length</code></li>
	<li><code>col == grid[i].length</code></li>
	<li><code>1 &lt;= row, col &lt;= 100</code></li>
	<li><code>grid[i][j]</code> is <code>0</code> or <code>1</code>.</li>
	<li>There is exactly one island in grid.</li>
</ul>

<p><strong>Approach:</strong> For each land cell, add 4 for its four sides, then subtract 1 for every orthogonal neighbour that is also land, since a shared side is not part of the perimeter. Counting this over the whole grid gives the island perimeter.</p>

<p><strong>Complexity:</strong> O(row × col) time and O(1) extra space, excluding the input grid.</p>

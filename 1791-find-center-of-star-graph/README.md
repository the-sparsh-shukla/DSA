<h2><a href="https://leetcode.com/problems/find-center-of-star-graph/">1791. Find Center of Star Graph</a></h2>
<h3>Easy</h3>

<p>Daily Challenge solution (31 Dec 2026), mirrored from the <code>leetcode-daily-challenge</code> repo. Given the edges of a star graph, return its center — the one node connected to every other node.</p>

<p><strong>Approach:</strong> Any two edges share exactly one node, and that shared node is the center. Compare the first edge's endpoints with the second edge: whichever endpoint of the first edge also appears in the second edge is the center.</p>

<p><strong>Complexity:</strong> O(1) time and O(1) space.</p>

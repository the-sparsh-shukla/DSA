<h2><a href="https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/">3530. Maximum Profit from Valid Topological Order in DAG</a></h2>
<h3>Hard</h3>

<p>Daily Challenge solution (29 Dec 2026), mirrored from the <code>leetcode-daily-challenge</code> repo. Given a DAG, order its vertices in a valid topological order to maximise the profit, where placing a vertex at a 1-indexed position <code>p</code> earns <code>score[vertex] * p</code>.</p>

<p><strong>Approach:</strong> Dynamic programming over subsets. For each vertex store its prerequisites as a bitmask. <code>dp[mask]</code> is the best profit for the set <code>mask</code> placed first; the next position is <code>popcount(mask) + 1</code>. Try adding any vertex whose prerequisites are all already in <code>mask</code> and keep the maximum over all transitions. The answer is <code>dp[(1 &lt;&lt; n) - 1]</code>.</p>

<p><strong>Complexity:</strong> O(n * 2^n) time and O(2^n) space.</p>

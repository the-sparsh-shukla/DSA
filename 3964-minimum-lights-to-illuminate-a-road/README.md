<h2><a href="https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/">3964. Minimum Lights to Illuminate a Road</a></h2>
<h3>Medium</h3>

<p>Daily Challenge solution (28 Dec 2026), mirrored from the <code>leetcode-daily-challenge</code> repo. Each existing light at index <code>i</code> with value <code>v</code> illuminates the range <code>[i - v, i + v]</code>, clamped to the road. Return the minimum number of additional lights needed so every position is illuminated.</p>

<p><strong>Approach:</strong> Use a difference array to mark every cell already covered by an existing light's range in O(n). Then scan left to right: whenever a cell is still uncovered, greedily place a new light at the next position (covering itself and its immediate neighbours) and mark that neighbourhood covered.</p>

<p><strong>Complexity:</strong> O(n) time and O(n) space.</p>

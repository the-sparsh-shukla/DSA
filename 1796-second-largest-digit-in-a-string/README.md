<h2><a href="https://leetcode.com/problems/second-largest-digit-in-a-string/">1796. Second Largest Digit in a String</a></h2>
<h3>Easy</h3>

<p>Daily Challenge solution (2 Jan 2027), mirrored from the <code>leetcode-daily-challenge</code> repo. Given an alphanumeric string, return the second largest numerical digit that appears in it, or -1 if it does not exist.</p>

<p><strong>Approach:</strong> Make one pass over the string, tracking the largest and second largest distinct digits seen so far. When a digit beats the current largest, the old largest becomes the second largest; otherwise a digit between the two replaces the second largest. Characters that are not digits are ignored.</p>

<p><strong>Complexity:</strong> O(n) time and O(1) space, where n is the length of the string.</p>

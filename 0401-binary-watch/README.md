<h2><a href="https://leetcode.com/problems/binary-watch/">401. Binary Watch</a></h2><h3>Easy</h3><hr><p>A binary watch has <code>4</code> LEDs on the top to represent the hours (<code>0</code> to <code>11</code>), and the <code>6</code> LEDs on the bottom to represent the minutes (<code>0</code> to <code>59</code>).</p>

<p>Each LED represents a zero or one, with the least significant bit on the right.</p>

<p>Given an integer <code>turnedOn</code> which indicates the number of turned-on LEDs in the current time, return all possible times the watch could represent.</p>

<p>Return the answer as a list of strings which represent times in the format <code>"H:MM"</code>, where <code>"H"</code> is the hour and <code>"MM"</code> is the minute.</p>

<p>Note that minutes must be two digits, for example <code>"0:05"</code>. Hours must not contain a leading zero, for example <code>"0:05"</code> is valid, but <code>"00:05"</code> and <code>"00:5"</code> are not.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> turnedOn = 1
<strong>Output:</strong> ["0:01","0:02","0:04","0:08","0:16","0:32","1:00","2:00","4:00","8:00"]
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> turnedOn = 9
<strong>Output:</strong> []
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= turnedOn &lt;= 10</code></li>
</ul>

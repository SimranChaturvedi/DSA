This file contains Dry-run of famous RemoveOutermostParentheses leetcode problem

Input = s = "(()())(())"
Output = ()()()

Initial values
result = ""
openCount = 0

| Step | char | openCount Before | Action                 | openCount After | result   |
| ---- | ---- | ---------------- | ---------------------- | --------------- | -------- |
| 1    | (    | 0                | skip (outermost)       | 1               | ""       |
| 2    | (    | 1                | append                 | 2               | "("      |
| 3    | )    | 2                | append                 | 1               | "()"     |
| 4    | (    | 1                | append                 | 2               | "()("    |
| 5    | )    | 2                | append                 | 1               | "()()"   |
| 6    | )    | 1                | skip (outermost close) | 0               | "()()"   |
| 7    | (    | 0                | skip (outermost)       | 1               | "()()"   |
| 8    | (    | 1                | append                 | 2               | "()()("  |
| 9    | )    | 2                | append                 | 1               | "()()()" |
| 10   | )    | 1                | skip (outermost close) | 0               | "()()()" |



Pattern:
if '(' → add only if openCount > 0
if ')' → decrease first, then add if openCount > 0


Time Complexity - O(n)
Space Complexity - O(n)

Can we do better than O(n) space? - No
Because we must return a new string so O(n) space is unavoidable 

We iterate once through the string so time complexity is O(n), and we use StringBuilder to store result so space complexity is O(n).
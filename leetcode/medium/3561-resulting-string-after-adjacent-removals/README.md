# Resulting String After Adjacent Removals

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s` consisting of lowercase English letters.

You  **must**  repeatedly perform the following operation while the string `s` has  **at least**  two  **consecutive** characters:

- Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
- Shift the remaining characters to the left to fill the gap.

Return the resulting string after no more operations can be performed.

 **Note:**  Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "abc"

 **Output:**  "c"

 **Explanation:** 

- Remove "ab" from the string, leaving "c" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "c".

 **Example 2:** 

 **Input:**  s = "adcb"

 **Output:**  ""

 **Explanation:** 

- Remove "dc" from the string, leaving "ab" as the remaining string.
- Remove "ab" from the string, leaving "" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "".

 **Example 3:** 

 **Input:**  s = "zadb"

 **Output:**  "db"

 **Explanation:** 

- Remove "za" from the string, leaving "db" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "db".

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 80 ms (beats 88.07%)  
**Memory:** 48 MB (beats 50.46%)  
**Submitted:** 2026-12-05T06:50:13.129Z  

```java

class Solution {
    public String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {

            if (stack.length() > 0) {

                char last = stack.charAt(stack.length() - 1);

                int diff = Math.abs(last - c);

                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(c);
        }

        return stack.toString();
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)
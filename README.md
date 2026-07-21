Longest Valid Parentheses
Problem Statement
Given a string containing only the characters '(' and ')', find the length of the longest valid (well-formed) parentheses substring.

Example
Input: (() Output:

2

Approach:
Use a stack to store the indices of opening parentheses.

Initialize the stack with -1 as the base index.

Traverse the string from left to right.

Push the index of every '(' onto the stack.

For every ')', pop the top element.

If the stack becomes empty, push the current index as the new base.

Otherwise, calculate the current valid substring length and update the maximum length.

Algorithm:

Create a stack and push -1.

Traverse the string.

If the current character is '(', push its index.

If the current character is ')':

Pop the stack.

If the stack is empty, push the current index.


Otherwise, calculate the length using:

currentIndex - stack.peek()

Update the maximum length.

Return the maximum length.

Time Complexity
O(n)

Space Complexity
O(n)

Language
Java

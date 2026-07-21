import java.util.Stack;

public class Solution {

    public int longestValidParentheses(String s) {

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {

                stack.push(i);

            } else {

                stack.pop();

                if (stack.isEmpty()) {

                    stack.push(i);

                } else {

                    int length = i - stack.peek();

                    if (length > max) {
                        max = length;
                    }
                }
            }
        }

        return max;
    }

    public static void main(String[] args) {

        Solution obj = new Solution();

        String s1 = "(()";
        String s2 = ")()())";
        String s3 = "";

        System.out.println(obj.longestValidParentheses(s1));
        System.out.println(obj.longestValidParentheses(s2));
        System.out.println(obj.longestValidParentheses(s3));
    }
}
import java.util.Stack;

public class ValidParenthesis {

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    return false;
                }

                else {
                    stack.pop();
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] testCases = {
                "()",
                "()()()",
                "((()))",
                "()))",
                "((()))",
                "",
        };

        System.out.println("Valid Parenthesis Checker Using Stack\n");

        for (String testCase : testCases) {
            boolean result = isValid(testCase);
            System.out.printf("Input: \"%s\" => %s%n", testCase, result);
        }
    }
}

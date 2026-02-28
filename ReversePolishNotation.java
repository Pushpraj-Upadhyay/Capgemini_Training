import java.util.Stack;

public class ReversePolishNotation {

    public static int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int b = stack.pop();
                int a = stack.pop();
                int result = 0;
                if (token.equals("+"))
                    result = a + b;
                else if (token.equals("-"))
                    result = a - b;
                else if (token.equals("*"))
                    result = a * b;
                else if (token.equals("/"))
                    result = a / b;
                stack.push(result);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    public static String infixToPostfix(String infix) {
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        for (char c : infix.toCharArray()) {
            if (Character.isDigit(c)) {
                postfix.append(c).append(" ");
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop()).append(" ");
                }
                stack.pop();
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                while (!stack.isEmpty() && stack.peek() != '(' && getPrecedence(c) <= getPrecedence(stack.peek())) {
                    postfix.append(stack.pop()).append(" ");
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop()).append(" ");
        }
        return postfix.toString();
    }

    public static String infixToPrefix(String infix) {
        String reversed = new StringBuilder(infix).reverse().toString();
        reversed = reversed.replace('(', '#').replace(')', '(').replace('#', ')');
        String postfix = infixToPostfix(reversed);
        return new StringBuilder(postfix).reverse().toString();
    }

    public static String postfixToInfix(String[] tokens) {
        Stack<String> stack = new Stack<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                String b = stack.pop();
                String a = stack.pop();
                stack.push("(" + a + token + b + ")");
            } else {
                stack.push(token);
            }
        }
        return stack.pop();
    }

    private static int getPrecedence(char op) {
        if (op == '+' || op == '-')
            return 1;
        if (op == '*' || op == '/')
            return 2;
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("=== Postfix (RPN) Evaluation ===\n");
        String[][] testCases = {
                { "2", "1", "+", "3", "*" },
                { "4", "13", "5", "/", "+" }
        };

        for (String[] testCase : testCases) {
            int result = evalRPN(testCase);
            System.out.print("Postfix: ");
            for (String token : testCase)
                System.out.print(token + " ");
            System.out.println("=> Result: " + result);
        }

        System.out.println("\n=== Infix to Postfix ===\n");
        String[] infixExpressions = { "2+1*3", "4+13/5", "(2+3)*4" };
        for (String infix : infixExpressions) {
            System.out.println("Infix: " + infix);
            System.out.println("Postfix: " + infixToPostfix(infix));
        }

        System.out.println("\n=== Postfix to Infix ===\n");
        for (String[] testCase : testCases) {
            System.out.print("Postfix: ");
            for (String token : testCase)
                System.out.print(token + " ");
            System.out.println("=> Infix: " + postfixToInfix(testCase));
        }
    }
}
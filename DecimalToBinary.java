import java.util.Stack;

public class DecimalToBinary {

    public static String decimalToBinary(int decimal) {
        if (decimal == 0) {
            return "0";
        }

        Stack<Integer> stack = new Stack<>();

        int num = decimal;
        while (num > 0) {
            stack.push(num % 2);
            num = num / 2;
        }

        StringBuilder binary = new StringBuilder();
        while (!stack.isEmpty()) {
            binary.append(stack.pop());
        }

        return binary.toString();
    }

    public static void main(String[] args) {
        int[] testCases = { 0, 5, 10, 25, 50, 100, 200, 500 };

        System.out.println("Decimal to Binary Using Stack\n");

        for (int decimal : testCases) {
            System.out.println("Decimal: " + decimal + "  =>  Binary: " + decimalToBinary(decimal));
        }
    }
}

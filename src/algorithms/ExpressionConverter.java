package algorithms;

import structures.MyStack;

public class ExpressionConverter {

    static int precedence(String op) {
        if (op.equals("+") || op.equals("-")) {
            return 1;
        }
        if (op.equals("*") || op.equals("/")) {
            return 2;
        }
        return 0;
    }

    static boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/");
    }

    static String[] getTokens(String expr) {
        String spaced = "";
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '+' || c == '-' || c == '*' || c == '/' || c == '(' || c == ')') {
                spaced = spaced + " " + c + " ";
            } else {
                spaced = spaced + c;
            }
        }
        return spaced.trim().split("\\s+");
    }

    static boolean shouldPop(String top, String cur, boolean strict) {
        if (strict) {
            return precedence(top) > precedence(cur);
        }
        return precedence(top) >= precedence(cur);
    }

    static String convert(String[] tokens, boolean strict) {
        MyStack stack = new MyStack();
        String result = "";

        for (int i = 0; i < tokens.length; i++) {
            String t = tokens[i];

            if (t.equals("(")) {
                stack.push(t);
            } else if (t.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    result = result + stack.pop() + " ";
                }
                stack.pop();
            } else if (isOperator(t)) {
                while (!stack.isEmpty() && shouldPop(stack.peek(), t, strict)) {
                    result = result + stack.pop() + " ";
                }
                stack.push(t);
            } else {
                result = result + t + " ";
            }
        }

        while (!stack.isEmpty()) {
            result = result + stack.pop() + " ";
        }
        return result.trim();
    }

    public static String infixToPostfix(String infix) {
        String[] tokens = getTokens(infix);
        return convert(tokens, false);
    }

    public static String infixToPrefix(String infix) {
        String[] tokens = getTokens(infix);
        String[] rev = new String[tokens.length];

        for (int i = 0; i < tokens.length; i++) {
            String t = tokens[tokens.length - 1 - i];
            if (t.equals("(")) {
                t = ")";
            } else if (t.equals(")")) {
                t = "(";
            }
            rev[i] = t;
        }

        String postfix = convert(rev, true);
        String[] parts = postfix.split(" ");
        String result = "";
        for (int i = parts.length - 1; i >= 0; i--) {
            result = result + parts[i];
            if (i > 0) {
                result = result + " ";
            }
        }
        return result;
    }

    public static int evaluatePostfix(String postfix) {
        MyStack stack = new MyStack();
        String[] tokens = postfix.split(" ");

        for (int i = 0; i < tokens.length; i++) {
            String t = tokens[i];

            if (isOperator(t)) {
                int b = Integer.parseInt(stack.pop());
                int a = Integer.parseInt(stack.pop());
                int r = 0;

                if (t.equals("+")) {
                    r = a + b;
                } else if (t.equals("-")) {
                    r = a - b;
                } else if (t.equals("*")) {
                    r = a * b;
                } else {
                    if (b == 0) {
                        System.out.println("Cannot divide by zero");
                        return 0;
                    }
                    r = a / b;
                }
                stack.push("" + r);
            } else {
                stack.push(t);
            }
        }
        return Integer.parseInt(stack.pop());
    }
}
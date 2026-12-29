package org.example;
import java.util.Stack;

public class StackExample {

    public static boolean isBalanced(String expression) {

        Stack<Character> stack = new Stack<>();

        for (char ch : expression.toCharArray()) {

            // Push opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }

            // Check closing brackets
            else if (ch == ')' || ch == '}' || ch == ']') {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String expression1 = "{[()]}";
        String expression2 = "{[(])}";
        String expression3 = "((a+b)*c)";

        System.out.println(expression1 + ": " + isBalanced(expression1));
        System.out.println(expression2 + ": " + isBalanced(expression2));
        System.out.println(expression3 + ": " + isBalanced(expression3));
    }
}
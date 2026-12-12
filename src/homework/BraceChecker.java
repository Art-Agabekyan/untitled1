package homework;

import java.util.Stack;

public class BraceChecker {
    private final String text;

    public BraceChecker(String text) {
        this.text = text;
    }

    public void check() {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            // Если открывающая скобка — кладём в стек
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            // Если закрывающая — проверяем соответствие
            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    System.out.println("Error: closed " + c + " without opened at " + i);
                    return;
                }
                char opened = stack.pop();
                if (getClosing(opened) != c) {
                    System.out.println("Error: opened " + opened + " but closed " + c + " at " + i);
                    return;
                }
            }
        }

        // После прохода по строке стек должен быть пустым
        if (!stack.isEmpty()) {
            System.out.println("Error: opened " + stack.peek() + " but not closed");
        } else {
            System.out.println("No errors");
        }
    }

    // Вспомогательный метод: возвращает правильную закрывающую скобку для открывающей
    private char getClosing(char opened) {
        switch (opened) {
            case '(': return ')';
            case '[': return ']';
            case '{': return '}';
            default: return ' ';
        }
    }
}

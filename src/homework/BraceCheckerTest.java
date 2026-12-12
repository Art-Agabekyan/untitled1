package homework;

public class BraceCheckerTest {
    public static void main(String[] args) {
        String[] tests = {
                "Hello from [Java]",   // правильно
                "{Hello (Java)}",      // правильно
                "{[()]}",              // правильно
                "Hello Java",          // правильно (скобок нет)
                "((()))",              // правильно
                "Hello from [Java)",   // ошибка: несоответствие
                "{[(])}",              // ошибка: неправильный порядок
                "Hello from Java]",    // ошибка: нет открывающей
                "{Hello Java",         // ошибка: не закрыта
                "(()"                  // ошибка: одна скобка лишняя
        };

        for (String t : tests) {
            System.out.println("Text: " + t);
            new BraceChecker(t).check();
            System.out.println();
        }
    }
}


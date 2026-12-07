package homework.dynamicarray;

public class DynamicArrayDemo {

    public static void main(String[] args) {

        DynamicArray da = new DynamicArray();

        // Тест 1 — добавить элементы
        da.add(5);
        da.add(10);
        da.add(15);
        da.add(20);
        da.add(25);
        System.out.println("Тест 1 — 5 добавленных чисел:");
        da.print(); // 5 10 15 20 25

        // Тест 2 — увеличение массива (больше 10 элементов)
        System.out.println("\nТест 2 — после добавления 15 чисел:");
        for (int i = 6; i <= 15; i++) {
            da.add(i * 10);
        }
        da.print();

        // Тест 3 — многократное увеличение (25+ элементов)
        System.out.println("\nТест 3 — после добавления 25+ чисел:");
        for (int i = 16; i <= 30; i++) {
            da.add(i);
        }
        da.print();

        // Тест 4 — получить элемент по индексу
        System.out.println("\nТест 4 — getByIndex:");
        System.out.println(da.getByIndex(0));   // первый элемент → 5
        System.out.println(da.getByIndex(29));  // последний добавленный → 30
        System.out.println(da.getByIndex(-1));  // отрицательный индекс → -1
        System.out.println(da.getByIndex(100)); // несуществующий → -1
    }
}

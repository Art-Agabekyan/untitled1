package homework.dynamicarray;

public class DynamicArray {

    // Это наш основной массив,
    // в котором будем хранить добавляемые элементы.
    private int[] array = new int[10];

    // Это количество добавленных
    // в наш массив элементов.
    private int size = 0;


    // Добавить новый элемент.
    public void add(int value) {
        // 1. Проверить, есть ли в массиве свободное место.
        // 2. Если места нет, вызвать метод extend().
        if (size == array.length) {
            extend();
        }
        // 3. Добавить новый элемент.
        array[size] = value;
        // 4. Увеличить значение size.
        size++;
    }


    // Увеличить ёмкость массива.
    private void extend() {
        // 1. Создать новый массив на 10 элементов
        //    больше старого.
        int[] newArray = new int[array.length + 10];

        // 2. Скопировать все элементы старого
        //    массива в новый.
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }

        // 3. Привязать переменную array
        //    к новому массиву.
        array = newArray;
    }


    // Вернуть элемент по заданному индексу.
    // Если index находится в диапазоне от 0 до size - 1,
    // вернуть элемент. Иначе вернуть -1.
    public int getByIndex(int index) {
        if (index >= 0 && index <= size - 1) {
            return array[index];
        }
        return -1;
    }


    // Вывести все добавленные в массив элементы.
    // Вывести только size элементов.
    public void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}

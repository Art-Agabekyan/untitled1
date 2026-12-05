package homeworks.employee;

public class EmployeeStorage {
    private Employee[] employees = new Employee[10];
    private int size = 0;

    // 1. Добавление сотрудника
    public void add(Employee employee) {
        if (size == employees.length) {
            extend();
        }
        employees[size++] = employee;
    }

    // Расширение массива, когда места кончились
    private void extend() {
        Employee[] tmp = new Employee[employees.length + 10];
        for (int i = 0; i < employees.length; i++) {
            tmp[i] = employees[i];
        }
        employees = tmp;
    }

    // 2. Печать всех добавленных сотрудников
    public void printAll() {
        if (size == 0) {
            System.out.println("No employees added yet.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println("Employee " + (i + 1) + ":");
            System.out.println(employees[i]);
            System.out.println();
        }
    }

    // 3. Поиск по ID
    public Employee getByID(String employeeID) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(employeeID)) {
                return employees[i];
            }
        }
        return null;
    }

    // 4. Поиск по названию компании — печатает всех подходящих
    public void printByCompany(String companyName) {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().equalsIgnoreCase(companyName)) {
                System.out.println(employees[i].getName() + " " +
                        employees[i].getSurname() + " - " +
                        employees[i].getPosition());
                count++;
            }
        }
        if (count == 0) {
            System.out.println("No employees found for company " + companyName + ".");
        }
    }
}

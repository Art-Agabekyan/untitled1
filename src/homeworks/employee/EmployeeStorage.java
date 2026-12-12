package homeworks.employee;

public class EmployeeStorage {
    private Employee[] employees = new Employee[10];
    private int size = 0;

    public void add(Employee employee) {
        if (getById(employee.getEmployeeID()) != null) {
            System.out.println("Employee with ID " + employee.getEmployeeID() + " already exists.");
            return;
        }
        if (size == employees.length) {
            extend();
        }
        employees[size++] = employee;
    }

    private void extend() {
        Employee[] tmp = new Employee[employees.length * 2];
        System.arraycopy(employees, 0, tmp, 0, employees.length);
        employees = tmp;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No employees yet.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
            System.out.println();
        }
    }

    public Employee getById(String id) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }
        return null;
    }

    public void printByCompanyName(String name) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            Company c = employees[i].getCompany();
            if (c != null && c.getName().equalsIgnoreCase(name)) {
                System.out.println(employees[i]);
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found in company \"" + name + "\".");
        }
    }

    public void printByCompanyId(String id) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            Company c = employees[i].getCompany();
            if (c != null && c.getCompanyId().equals(id)) {
                System.out.println(employees[i].getEmployeeID() + " - " +
                        employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for company ID " + id + ".");
        }
    }
}

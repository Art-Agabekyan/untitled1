package homeworks.employee;

import java.util.Scanner;

public class EmployeeDemo {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeStorage storage = new EmployeeStorage();

    public static void main(String[] args) {
        boolean isRunning = true;
        while (isRunning) {
            printCommands();
            int command = Integer.parseInt(scanner.nextLine());
            switch (command) {
                case 0:
                    isRunning = false;
                    System.out.println("Program finished.");
                    break;
                case 1:
                    addEmployee();
                    break;
                case 2:
                    storage.printAll();
                    break;
                case 3:
                    searchByID();
                    break;
                case 4:
                    searchByCompany();
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }
    }

    private static void printCommands() {
        System.out.println("Please input 0 for EXIT");
        System.out.println("Please input 1 for ADD EMPLOYEE");
        System.out.println("Please input 2 for PRINT ALL EMPLOYEES");
        System.out.println("Please input 3 for SEARCH EMPLOYEE BY ID");
        System.out.println("Please input 4 for SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.print("Input: ");
    }

    private static void addEmployee() {
        System.out.println("Please input employee name:");
        String name = scanner.nextLine();

        System.out.println("Please input employee surname:");
        String surname = scanner.nextLine();

        System.out.println("Please input employee ID:");
        String employeeID = scanner.nextLine();

        System.out.println("Please input employee salary:");
        double salary = Double.parseDouble(scanner.nextLine());

        System.out.println("Please input employee company:");
        String company = scanner.nextLine();

        System.out.println("Please input employee position:");
        String position = scanner.nextLine();

        Employee employee = new Employee(name, surname, employeeID, salary, company, position);
        storage.add(employee);
        System.out.println("Employee successfully added!");
    }

    private static void searchByID() {
        System.out.println("Please input employee ID:");
        String employeeID = scanner.nextLine();
        Employee employee = storage.getByID(employeeID);
        if (employee == null) {
            System.out.println("Employee with ID " + employeeID + " not found.");
        } else {
            System.out.println("Employee found:");
            System.out.println(employee);
        }
    }

    private static void searchByCompany() {
        System.out.println("Please input company name:");
        String companyName = scanner.nextLine();
        storage.printByCompany(companyName);
    }
}

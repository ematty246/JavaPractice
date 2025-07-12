package com.exercise4;

public class EmployeeManagementSystem {
    static Employee[] employees = new Employee[100];
    static int count = 0;

    // Add Employee
    public static void addEmployee(int id, String name, String position, double salary) {
        if (count >= employees.length) {
            System.out.println("Employee array is full!");
            return;
        }
        employees[count++] = new Employee(id, name, position, salary);
        System.out.println("Employee added.");
    }

    public static void searchEmployee(int id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].employeeId == id) {
                System.out.println("Employee found:");
                employees[i].printInfo();
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    public static void displayAllEmployees() {
        if (count == 0) {
            System.out.println("No employees to display.");
            return;
        }
        System.out.println("Employee List:");
        for (int i = 0; i < count; i++) {
            employees[i].printInfo();
        }
    }

    public static void deleteEmployee(int id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].employeeId == id) {
                // Shift all elements to the left
                for (int j = i; j < count - 1; j++) {
                    employees[j] = employees[j + 1];
                }
                employees[--count] = null; // remove last item
                System.out.println("Employee deleted.");
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    public static void main(String[] args) {
        addEmployee(1, "Alice", "Manager", 60000);
        addEmployee(2, "Bob", "Developer", 50000);
        addEmployee(3, "Charlie", "Designer", 45000);

        System.out.println();
        displayAllEmployees();

        System.out.println();
        searchEmployee(2);

        System.out.println();
        deleteEmployee(2);

        System.out.println();
        displayAllEmployees();
    }
}

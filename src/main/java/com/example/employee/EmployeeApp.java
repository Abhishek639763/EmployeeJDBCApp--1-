package com.example.employee;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class EmployeeApp {

    private final EmployeeDAO dao = new EmployeeDAO();
    private final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EmployeeApp app = new EmployeeApp();
        try {
            Database.initSchema();
            app.menu();
        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void menu() throws SQLException {
        while (true) {
            System.out.println("\n=== Employee DB App ===");
            System.out.println("1) Add Employee");
            System.out.println("2) View All Employees");
            System.out.println("3) View Employee by ID");
            System.out.println("4) Update Employee");
            System.out.println("5) Delete Employee");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> add();
                case "2" -> viewAll();
                case "3" -> viewById();
                case "4" -> update();
                case "5" -> delete();
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void add() throws SQLException {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Role: ");
        String role = sc.nextLine().trim();
        System.out.print("Salary: ");
        double salary = Double.parseDouble(sc.nextLine().trim());

        Employee e = new Employee(name, role, salary);
        int id = dao.addEmployee(e);
        System.out.println("Inserted employee with ID: " + id);
    }

    private void viewAll() throws SQLException {
        List<Employee> list = dao.getAll();
        if (list.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            list.forEach(System.out::println);
        }
    }

    private void viewById() throws SQLException {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        Employee e = dao.getById(id);
        if (e == null) System.out.println("Employee not found.");
        else System.out.println(e);
    }

    private void update() throws SQLException {
        System.out.print("Enter ID to update: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        Employee existing = dao.getById(id);
        if (existing == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("New name (" + existing.getName() + "): ");
        String name = sc.nextLine().trim();
        if (name.isBlank()) name = existing.getName();

        System.out.print("New role (" + existing.getRole() + "): ");
        String role = sc.nextLine().trim();
        if (role.isBlank()) role = existing.getRole();

        System.out.print("New salary (" + existing.getSalary() + "): ");
        String sal = sc.nextLine().trim();
        double salary = sal.isBlank() ? existing.getSalary() : Double.parseDouble(sal);

        Employee updated = new Employee(id, name, role, salary);
        boolean ok = dao.update(updated);
        System.out.println(ok ? "Updated successfully." : "Update failed.");
    }

    private void delete() throws SQLException {
        System.out.print("Enter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        boolean ok = dao.delete(id);
        System.out.println(ok ? "Deleted successfully." : "Delete failed / not found.");
    }
}

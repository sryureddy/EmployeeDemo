package com.example.employeedemo;



import java.util.List;

import java.util.Scanner;

import java.time.LocalDate;



public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        while (true) {

            System.out.println("\n===== Emplyoees MENU =====");



            System.out.println("1. Insert Employee");



            System.out.println("2. Find Employee By ID");



            System.out.println("3. Display All Employees");



            System.out.println("4. Update Employee");



            System.out.println("5. Delete Employee");



            System.out.println("6. Exit");



            int choice = sc.nextInt();

            switch (choice) {

            case 1:

            	Employee e = new Employee();

                System.out.print("Enter ID: ");

                e.setId(sc.nextInt());

                sc.nextLine();

                System.out.print("Enter Name: ");

                e.setName(sc.nextLine());

                System.out.print("Enter Department: ");

                e.setDept(sc.nextLine());

                System.out.print("Enter Salary: ");

                e.setSalary(sc.nextDouble());

                System.out.print("Enter Date (yyyy-mm-dd): ");

                e.setDate(LocalDate.parse(sc.next()));

                dao.save(e);

                System.out.println("Employee Saved");

                break;

            case 2:

                System.out.print("Enter ID: ");

                int id = sc.nextInt();

                Employee employee = dao.findById(id);

                if (employee != null) {

                    System.out.println(employee.getId());

                    System.out.println(employee.getName());

                    System.out.println(employee.getDept());

                    System.out.println(employee.getSalary());

                    System.out.println(employee.getDate());

                } else {

                    System.out.println("Employee Not Found");

                }

                break;

            case 3:

                List<Employee> employees = dao.findAll();

                for (Employee emp : employees) {

                    System.out.println(

                    		emp.getId() + " "

                            + emp.getName() + " "

                            + emp.getDept() + " "

                            + emp.getSalary()  + " "

                            + emp.getDate());

                }

                break;

            case 4:

                System.out.print("Enter Employee ID: ");

                int updateId = sc.nextInt();

                Employee up = dao.findById(updateId);

                if (up != null) {

                    sc.nextLine();

                    System.out.print("New Name: ");

                    up.setName(sc.nextLine());

                    System.out.print("New Departmet: ");

                    up.setDept(sc.nextLine());

                    System.out.print("New Salary: ");

                    up.setSalary(sc.nextDouble());

                    System.out.print("New Date: ");

                    up.setDate(LocalDate.parse(sc.next()));

                    dao.update(up);

                    System.out.println("Updated");

                }

                break;

            case 5:

                System.out.print("Enter Employee ID: ");

                int deleteId = sc.nextInt();

                dao.delete(deleteId);

                System.out.println("Deleted");

                break;

            case 6:

                System.out.println("Thank You");

                sc.close();

                System.exit(0);

            }

        }

    }

}
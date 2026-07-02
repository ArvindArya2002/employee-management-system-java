package com.ems.main;

import java.util.List;
import com.ems.dao.EmployeeDAO;
import com.ems.dao.EmployeeDAOImpl;
import com.ems.model.Employee;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		EmployeeDAO dao = new EmployeeDAOImpl();
		while (true) {
			System.out.println("\n===== Employee Management System =====");
			System.out.println("1. Add Employee");
			System.out.println("2. View All Employees");
			System.out.println("3. Search Employee By ID");
			System.out.println("4. Update Employee");
			System.out.println("5. Delete Employee");
			System.out.println("6. Exit");
			System.out.print("Enter Choice : ");
			Scanner sc = new Scanner(System.in);
			int choice = sc.nextInt();
			switch (choice) {

			case 1: {
				System.out.print("Enter Name: ");
				sc.nextLine();
				String name = sc.nextLine();
				if (name.trim().isEmpty()) {
				    System.out.println("Name cannot be empty.");
				    break;
				}
				System.out.print("Enter Department: ");
				String department = sc.nextLine();
				if (department.trim().isEmpty()) {
				    System.out.println("Department cannot be empty.");
				    break;
				}
				System.out.print("Enter Salary: ");
				double salary = sc.nextDouble();
				if (salary <= 0) {
				    System.out.println("Salary must be greater than 0.");
				    break;
				}
				Employee employee = new Employee(name, department, salary);

				dao.addEmployee(employee);
				break;
			}

			case 2: {
				List<Employee> employees = dao.getAllEmployees();
				if(employees.isEmpty()) {
				    System.out.println("No employees found.");
				}
				for (Employee emp : employees) {
					System.out.println("ID : " + emp.getId());
					System.out.println("Name : " + emp.getName());
					System.out.println("Department : " + emp.getDepartment());
					System.out.println("Salary : " + emp.getSalary());
					System.out.println("---------------------");
				}
				break;
			}

			case 3: {
				System.out.print("Enter Employee ID: ");
				int id = sc.nextInt();
				Employee employe = dao.getEmployeeById(id);
				if (employe != null) {

					System.out.println("ID : " + employe.getId());
					System.out.println("Name : " + employe.getName());
					System.out.println("Department : " + employe.getDepartment());
					System.out.println("Salary : " + employe.getSalary());

				} else {

					System.out.println("Employee Not Found!");

				}
				break;
			}

			case 4: {
				System.out.print("Enter Employee ID: ");
				int id = sc.nextInt();
				System.out.print("Enter Name: ");
				sc.nextLine();
				String name = sc.nextLine();
				if (name.trim().isEmpty()) {
				    System.out.println("Name cannot be empty.");
				    break;
				}
				System.out.print("Enter Department: ");
				String department = sc.nextLine();
				if (department.trim().isEmpty()) {
				    System.out.println("Department cannot be empty.");
				    break;
				}
				System.out.print("Enter Salary: ");
				double salary = sc.nextDouble();
				if (salary <= 0) {
				    System.out.println("Salary must be greater than 0.");
				    break;
				}
				Employee employee = new Employee(id, name, department, salary);
				dao.updateEmployee(employee);
				break;
			}

			case 5: {
				System.out.print("Enter Employee ID: ");
				int id = sc.nextInt();
				dao.deleteEmployee(id);
				break;
			}

			case 6:
				System.out.println("Thank You!");
				sc.close();
				return;

			default:
				System.out.println("Invalid Choice");
			}
		}
	}
}
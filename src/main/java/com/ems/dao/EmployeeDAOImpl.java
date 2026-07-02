package com.ems.dao;

import com.ems.model.Employee;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.ems.model.Employee;
import com.ems.util.DBConnection;
import java.sql.SQLException;

public class EmployeeDAOImpl implements EmployeeDAO {

	@Override
	public void addEmployee(Employee employee) {
		String query = "INSERT INTO employee(name, department, salary) VALUES(?, ?, ?)";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query);) {

			ps.setString(1, employee.getName());
			ps.setString(2, employee.getDepartment());
			ps.setDouble(3, employee.getSalary());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				System.out.println("Employee Added Successfully!");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> employeeList = new ArrayList<>();
		String query = "SELECT * FROM employee";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(query);
				ResultSet rs = ps.executeQuery();) {
			while (rs.next()) {

				Employee employee = new Employee();

				employee.setId(rs.getInt("id"));
				employee.setName(rs.getString("name"));
				employee.setDepartment(rs.getString("department"));
				employee.setSalary(rs.getDouble("salary"));

				employeeList.add(employee);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return employeeList;
	}

	@Override
	public Employee getEmployeeById(int id) {
		Employee employee = null;
		String query = "SELECT * FROM employee WHERE id = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query);) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery();) {

				if (rs.next()) {

					employee = new Employee();

					employee.setId(rs.getInt("id"));
					employee.setName(rs.getString("name"));
					employee.setDepartment(rs.getString("department"));
					employee.setSalary(rs.getDouble("salary"));
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return employee;
	}

	@Override
	public void updateEmployee(Employee employee) {
		String query = "UPDATE employee SET name=?, department=?, salary=? where id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query);) {
			ps.setString(1, employee.getName());
			ps.setString(2, employee.getDepartment());
			ps.setDouble(3, employee.getSalary());
			ps.setInt(4, employee.getId());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				System.out.println("Employee Updated Successfully!");
			} else {
				System.out.println("Enter id does not exist..");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteEmployee(int id) {
		String query = "DELETE FROM employee WHERE id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query);) {
			ps.setInt(1, id);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				System.out.println("Employee Deleted Successfully!");
			} else {
				System.out.println("Enter id does not exist..");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}

package com.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.example.config.DBConnection;
import com.example.model.*;

@Repository
public class EmployeeDAO {

	public static boolean addEmployee(Employee employee) throws SQLException {

		if (!isValidAge(employee.getDob())) {
			return false;
		}

		String sql = "insert into employee (name,dob,position,department_id) values(?,?,?,?)";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setString(1, employee.getName());
		ps.setString(2, employee.getDob());
		ps.setString(3, employee.getPosition());
		ps.setInt(4, employee.getDepartment_id());

		int row = ps.executeUpdate();

		if (row > 0) {
			return true;
		}
		return false;

	}

	public List<Employee> getEmployee() throws SQLException, ClassNotFoundException {
		List<Employee> employees = new ArrayList<Employee>();

		String sql = "SELECT e.id, e.name, e.dob, e.position, " + "e.department_id, d.name AS department "
				+ "FROM employee e " + "LEFT JOIN department d " + "ON e.department_id = d.id";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {

			Employee emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
			emp.setDepartment(rs.getString("department"));

			employees.add(emp);
		}
		return employees;

	}

	// GET EMPLOYEE BY ID
	public Employee getEmployeeById(int id) throws ClassNotFoundException, SQLException {

		String sql = "SELECT e.*, d.name AS department " + "FROM employee e " + "LEFT JOIN department d "
				+ "ON e.department_id = d.id " + "WHERE e.id = ?";

		try (Connection con = DBConnection.myConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {

				Employee emp = null;

				if (rs.next()) {

					emp = new Employee();

					emp.setId(rs.getInt("id"));
					emp.setName(rs.getString("name"));
					emp.setDob(rs.getString("dob"));
					emp.setPosition(rs.getString("position"));

					emp.setDepartment_id(rs.getInt("department_id"));

					emp.setDepartment(rs.getString("department"));
				}

				return emp;
			}
		}
	}

//	public static Employee getByEmployeeId(int id) throws ClassNotFoundException, SQLException {
//
//		Employee emp = null;
//
//		String sql = "SELECT e.id, e.name, e.dob, e.position, " + "e.department_id, d.name AS department "
//				+ "FROM employee e " + "LEFT JOIN department d " + "ON e.department_id = d.id";
//
//		Connection con = DBConnection.myConnection()
//		PreparedStatement ps = con.prepareStatement(sql)
//
//		ps.setInt(1, id);
//
//		ResultSet rs = ps.executeQuery();
//
//		while (rs.next()) {
//
//			emp = new Employee();
//			emp.setId(rs.getInt("id"));
//			emp.setName(rs.getString("name"));
//			emp.setDob(rs.getString("dob"));
//			emp.setPosition(rs.getString("position"));
//			emp.setDepartment(rs.getString("department_id"));
//			
//		}
//
//		return emp;
//	}

	public static boolean updateEmployee(Employee emp) throws SQLException {

		String sql = "update employee set name = ?,dob = ?,position = ?,department_id = ? where id = ?";

		int row = 0;

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setString(1, emp.getName());
		ps.setString(2, emp.getDob());
		ps.setString(3, emp.getPosition());
		// ps.setString(4, emp.getDepartment());
		ps.setInt(4, emp.getDepartment_id());
		ps.setInt(5, emp.getId());

		row = ps.executeUpdate();

		if (row > 0) {
			System.out.println("Update successfully.");
			return true;
		} else {
			System.out.println("Update fail.");
			return false;
		}
	}

	public static boolean isValidAge(String dob) {

		LocalDate birthDate = LocalDate.parse(dob);
		LocalDate today = LocalDate.now();

		int age = Period.between(birthDate, today).getYears();

		return age >= 18;
	}

	public static boolean deleteEmployee(int id) throws SQLException {

		String sql = "delete from employee where id = ?";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, id);

		int row = ps.executeUpdate();

		if (row > 0) {
			System.out.println("Delete successfully.");
			return true;
		} else {
			System.out.println("Delete fail.");
			return false;
		}
	}
}

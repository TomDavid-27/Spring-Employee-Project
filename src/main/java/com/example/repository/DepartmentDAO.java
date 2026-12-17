package com.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.config.DBConnection;
import com.example.model.*;

@Repository
public class DepartmentDAO {

	public static void addDepartment(Department department) throws SQLException {

		String sql = "insert into department (name,description) values(?,?)";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setString(1, department.getName());
		ps.setString(2, department.getDescription());

		int row = ps.executeUpdate();

		if (row > 0) {
			System.out.println("Inserted Successfully.");
		} else {
			System.out.println("Insert Fail.");
		}
	}

	public static List<Department> getDepartment() throws SQLException {

		List<Department> departments = new ArrayList<>();

		String sql = "select * from department";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();

		while (rs.next()) {

			Department dep = new Department();

			dep.setId(rs.getInt("id"));
			dep.setName(rs.getString("name"));
			dep.setDescription(rs.getString("description"));

			departments.add(dep);
		}

		return departments;
	}

	public static Department getByDepartmentId(int id) throws ClassNotFoundException, SQLException {

		Department dep = null;

		String sql = "select * from department where id = ?";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, id);

		ResultSet rs = ps.executeQuery();

		while (rs.next()) {

			dep = new Department();
			dep.setId(rs.getInt("id"));
			dep.setName(rs.getString("name"));
			dep.setDescription(rs.getString("description"));
		}

		return dep;
	}

	public static boolean deleteDepartment(int id) throws SQLException {

		String sql = "delete from department where id = ?";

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

	public static boolean updateDepartment(Department dep) throws SQLException {

		String sql = "update department set name = ?,description=?" + "where id =?";

		int row = 0;

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setString(1, dep.getName());
		ps.setString(2, dep.getDescription());
		ps.setInt(3, dep.getId());
	
		row = ps.executeUpdate();

		if (row > 0) {
			System.out.println("Update successfully.");
			return true;
		} else {
			System.out.println("Update fail.");
			return false;
		}
	}
}
 
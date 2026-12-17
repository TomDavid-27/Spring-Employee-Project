package com.example.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.model.Department;
import com.example.model.Employee;
import com.example.repository.DepartmentDAO;
import com.example.repository.EmployeeDAO;

@Controller
@RequestMapping("/employees")

public class EmployeeController {

	public final EmployeeDAO employeeDao;
	public final DepartmentDAO departmentDao;

	public EmployeeController(EmployeeDAO employeeDao, DepartmentDAO departmentDao) {
		this.employeeDao = employeeDao;
		this.departmentDao = departmentDao;
	}

	@GetMapping("/add")
	public String addEmployeeFrom(Model model) throws SQLException {

		List<Department> departments = DepartmentDAO.getDepartment();

//		System.out.println("Department count :"+departments.size());
//		for (Department dep : departments) {
//			System.out.println(dep.getId()+"-"+dep.getName());
//		}
		model.addAttribute("departments", departments);
		return "/add";
	}

	@PostMapping("/add")
	public String addEmployee(@RequestParam("name") String name, @RequestParam("dob") String dob,
			@RequestParam("position") String position, @RequestParam("department_id") int department_id, Model model)
			throws SQLException, ClassNotFoundException {
		Employee employee = new Employee();
		employee.setName(name);
		employee.setDob(dob);
		employee.setPosition(position);
		employee.setDepartment_id(department_id);

		EmployeeDAO.addEmployee(employee);

		return "redirect:/employees/list";
	}

	@GetMapping("/list")
	public String list(Model model) throws SQLException, ClassNotFoundException {
		List<Employee> employees = employeeDao.getEmployee();

		model.addAttribute("employees", employees);
		return "list";
	}

	@GetMapping("/edit")
	public String updateShowForm(@RequestParam("id") int id, Model model) throws ClassNotFoundException, SQLException {

		Employee employee = employeeDao.getEmployeeById(id);
		model.addAttribute("employee", employee);
		model.addAttribute("departments", departmentDao.getDepartment());

		return "/edit";
	}

	@PostMapping("/edit")
	public String edit(@RequestParam("id") int id, @RequestParam("name") String name, @RequestParam("dob") String dob,
			@RequestParam("position") String position, @RequestParam("department_id") int department_id, Model model)
			throws SQLException {

		Employee emp = new Employee();
		
		emp.setId(id);
		emp.setName(name);
		emp.setDob(dob);
		emp.setPosition(position);
		emp.setDepartment_id(department_id);

		boolean result = employeeDao.updateEmployee(emp);

		if (result) {
			System.out.println("Update successfull.");
		}

		return "redirect:/employees/list";
	}
	
	@GetMapping("/delete")
	public String delete(@RequestParam("id") int id) throws SQLException, ClassNotFoundException {
		
		boolean result = employeeDao.deleteEmployee(id);

		if (result) {
			System.out.println("Delete successful.");
		}

		return "redirect:/employees/list";
	}

}

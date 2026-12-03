package com.lamrin;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

	private JdbcTemplate jdbcTemplate;

	public void setJdbc(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// 1. INSERT
	public void addEmployee(Employee emp) {
		String sql = "INSERT INTO employee(email, name, department, salary) VALUES (?, ?, ?, ?)";
		jdbcTemplate.update(sql, emp.getEmail(), emp.getName(), emp.getDept(), emp.getSalary());
		System.out.println("Employee added successfully.");
	}

	// 2. READ ALL
	public List<Employee> getAllEmployees() {
		String sql = "SELECT * FROM employee";
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			Employee employee = new Employee();
			employee.setId(rs.getInt("id"));
			employee.setEmail(rs.getString("email"));
			employee.setName(rs.getString("name"));
			employee.setDept(rs.getString("department"));
			employee.setSalary(rs.getInt("salary"));
			return employee;
		});
	}

	// 3. SELECT BY ID
	public Employee getEmployeeById(int id) {
		String sql = "SELECT * FROM employee WHERE id = ?";
		return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
			Employee employee = new Employee();
			employee.setId(rs.getInt("id"));
			employee.setEmail(rs.getString("email"));
			employee.setName(rs.getString("name"));
			employee.setDept(rs.getString("department"));
			employee.setSalary(rs.getInt("salary"));
			return employee;
		}, id);
	}

	// 4. UPDATE
	public void updateEmployee(Employee emp) {
		String sql = "UPDATE employee SET email = ?, name = ?, department = ?, salary = ? WHERE id = ?";
		jdbcTemplate.update(sql, emp.getEmail(), emp.getName(), emp.getDept(), emp.getSalary(), emp.getId());
		System.out.println("Employee updated successfully.");
	}
	
	// 5. DELETE
	public void deleteEmployee(int id) {
		String sql = "DELETE FROM employee WHERE id = ?";
		jdbcTemplate.update(sql, id);
		System.out.println("Employee with ID " + id + " is deleted!");
	}
}

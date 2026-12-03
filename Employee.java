package com.lamrin;

public class Employee {

	private int id;
	private String email;
	private String name;
	private String dept;
	private int salary;

	public Employee() {
	}

	public Employee(int id, String email, String name, String dept, int salary) {
		this.id = id;
		this.email = email;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
	}

	public Employee(String email, String name, String dept, int salary) {
		this.email = email;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", email=" + email + ", name=" + name + ", dept=" + dept + ", salary=" + salary + "]";
	}
}

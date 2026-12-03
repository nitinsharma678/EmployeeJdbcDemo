package com.lamrin;

import java.util.List;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

        EmployeeRepository repository = context.getBean(EmployeeRepository.class);

        // ADD
        Employee newEmployee = new Employee("amit@gmail.com", "Amit", "IT", 60000);
        repository.addEmployee(newEmployee);

        // GET ALL
        System.out.println("\nAll Employees:");
        List<Employee> employees = repository.getAllEmployees();
        for (Employee e : employees) {
            System.out.println(e);
        }

        // GET BY ID
        System.out.println("\nEmployee with ID 1:");
        Employee e = repository.getEmployeeById(1);
        System.out.println(e);

        // UPDATE
        Employee updatedEmployee = new Employee(1, "rahul.updated@gmail.com", "Rahul Sharma", "Java", 75000);
        repository.updateEmployee(updatedEmployee);

        // DELETE
        repository.deleteEmployee(2);
    }
}

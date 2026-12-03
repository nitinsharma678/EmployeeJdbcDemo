package com.lamrin;

import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class SpringConfig {

	@Bean
	public DataSource getDataSource() {
		DriverManagerDataSource manager = new DriverManagerDataSource();
		manager.setDriverClassName("com.mysql.cj.jdbc.Driver");
		manager.setUrl("jdbc:mysql://localhost:3306/employee_db");
		manager.setUsername("root");
		manager.setPassword("admin123");
		return manager;
	}
	   
	@Bean
	public JdbcTemplate getJdbcTemplate() {
		JdbcTemplate jdbctemp = new JdbcTemplate();
		jdbctemp.setDataSource(getDataSource());
		return jdbctemp;
	}
	   
	@Bean
	public EmployeeRepository employeeRepo() {
		EmployeeRepository repo = new EmployeeRepository();
		repo.setJdbc(getJdbcTemplate());
		return repo;
	}
}

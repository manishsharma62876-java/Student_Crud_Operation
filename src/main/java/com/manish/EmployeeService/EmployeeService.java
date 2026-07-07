package com.manish.EmployeeService;

import java.util.List;

import com.manish.entity.Employee;

public interface EmployeeService {

	Employee save(Employee employee);
	
	List<Employee> insertAll(List<Employee> employee);
	
	List<Employee> getAllEmployee();
	
	Employee getEmployeeById(Long empId);
	
	Employee updateEmployee(Long  empld,Employee employee);
}

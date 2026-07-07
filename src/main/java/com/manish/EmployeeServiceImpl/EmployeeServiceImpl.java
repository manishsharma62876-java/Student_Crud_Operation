package com.manish.EmployeeServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manish.EmployeeService.EmployeeService;
import com.manish.entity.Employee;
import com.manish.exception.ResourceNotFoundException;
import com.manish.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	@Override
	public Employee save(Employee employee) {
		Employee save = employeeRepository.save(employee);
		return save;
	}

	@Override
	public List<Employee> insertAll(List<Employee> employee) {
		List<Employee> employees = employeeRepository.saveAll(employee);
		return employees;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> employees = employeeRepository.findAll();
		return employees;
	}

	@Override
	public Employee getEmployeeById(Long empId) {
		Employee employe = employeeRepository.findById(empId).orElseThrow(() -> new ResourceNotFoundException("id not found with"));
		return employe;
	}

	@Override
	public Employee updateEmployee(Long empld, Employee employee) {
		Employee existingemployee = employeeRepository.findByEmpId(empld).orElseThrow(() -> new ResourceNotFoundException("id not found with::"));
		
		existingemployee.setEmpName(employee.getEmpName());
		existingemployee.setEmpAge(employee.getEmpAge());
		existingemployee.setEmpDept(employee.getEmpDept());
		existingemployee.setEmpSal(employee.getEmpSal());
		existingemployee.setMobileNumber(employee.getMobileNumber());
		existingemployee.setCity(employee.getCity());
		existingemployee.setActiveStatus(employee.getActiveStatus());
		
		Employee updated = employeeRepository.save(existingemployee);
		return updated;
	}



	
}

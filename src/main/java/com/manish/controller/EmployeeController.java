package com.manish.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manish.EmployeeService.EmployeeService;
import com.manish.entity.Employee;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Api/Employee")
public class EmployeeController {

	private final EmployeeService employeeservice;

	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody@Valid Employee employee) {
		Employee save = employeeservice.save(employee);
		return new ResponseEntity<>(save, HttpStatus.CREATED);
	}

	@PostMapping("/SaveAll")
	public ResponseEntity<List<Employee>> saveAllEmployee(@RequestBody List<Employee> employee){
		List<Employee> insertAll = employeeservice.insertAll(employee);
		return new ResponseEntity<>(insertAll , HttpStatus.CREATED);
	}
	
	@GetMapping("/allData")
	public ResponseEntity<List<Employee>> getAllEmployees(){
		List<Employee> allEmployee = employeeservice.getAllEmployee();
		return new ResponseEntity<>(allEmployee , HttpStatus.OK);
	}
	
	@GetMapping("/{empId}")
	public ResponseEntity<Employee> getEmployeeById(@RequestParam Long empId){
		Employee employeeById = employeeservice.getEmployeeById(empId);
		return new ResponseEntity<>(employeeById , HttpStatus.OK);
	}
	
	@PutMapping("/{empId}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long empId , @RequestBody Employee employee){
		Employee updateEmployee = employeeservice.updateEmployee(empId, employee);
		return new ResponseEntity<>(updateEmployee , HttpStatus.OK);
	}
}

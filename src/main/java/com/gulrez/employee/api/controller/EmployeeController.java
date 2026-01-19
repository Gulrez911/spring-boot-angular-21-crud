package com.gulrez.employee.api.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gulrez.employee.api.entity.Employee;
import com.gulrez.employee.api.exception.ResourceNotFoundException;
import com.gulrez.employee.api.repository.EmployeeRepository;

//@CrossOrigin(origins = "http://localhost:8081")
@CrossOrigin("*")
@RestController
@RequestMapping("/api")
public class EmployeeController {

	@Autowired
	EmployeeRepository employeeRepository;

	@GetMapping("/employees")
	public ResponseEntity<List<Employee>> getAllEmployees(@RequestParam(required = false) String title) {
		List<Employee> employees = new ArrayList<Employee>();

		if (title == null)
			employeeRepository.findAll().forEach(employees::add);
		else
			employeeRepository.findByEmail(title).forEach(employees::add);

//		if (tutorials.isEmpty()) {
//			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//		}

		return new ResponseEntity<>(employees, HttpStatus.OK);
	}

	@GetMapping("/employees/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Not found Tutorial with id = " + id));

		return new ResponseEntity<>(employee, HttpStatus.OK);
	}

	@PostMapping("/employees")
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
//		Employee tutorial = employeeRepository
//				.save(new Employee(employee.get, tutorial.getDescription(), true));

		Employee employee2 = employeeRepository.save(employee);

		return new ResponseEntity<>(employee2, HttpStatus.CREATED);
	}

	@PutMapping("/employees/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable("id") long id, @RequestBody Employee employee) {
		Employee _employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Not found Employee with id = " + id));

		_employee.setFirstname(_employee.getFirstname());
		_employee.setLastname(_employee.getLastname());
		_employee.setEmail(_employee.getEmail());
		_employee.setPhoneno(_employee.getPhoneno());
		_employee.setIscontract(_employee.isIscontract());

		return new ResponseEntity<>(employeeRepository.save(_employee), HttpStatus.OK);
	}

	@DeleteMapping("/employees/{id}")
	public ResponseEntity<HttpStatus> deleteEmployees(@PathVariable("id") long id) {
		employeeRepository.deleteById(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@DeleteMapping("/employees")
	public ResponseEntity<HttpStatus> deleteAllEmployees() {
		employeeRepository.deleteAll();

		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

//	@GetMapping("/employees/published")
//	public ResponseEntity<List<Employee>> findByPublished() {
//		List<Employee> tutorials = employeeRepository.findByPublished(true);
//
//		if (tutorials.isEmpty()) {
//			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//		}
//
//		return new ResponseEntity<>(tutorials, HttpStatus.OK);
//	}
}

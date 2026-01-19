package com.gulrez.employee.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gulrez.employee.api.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
//	List<Employee> findByPublished(boolean published);

	List<Employee> findByEmail(String email);
}

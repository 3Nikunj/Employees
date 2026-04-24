package com.sample.Employees.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.Employees.models.Employee;
import com.sample.Employees.repository.Repository;

@Service
public class Emp_Service {
	// Dependency Injection
	@Autowired
	private Repository repo;
	
	// Create Employee
	public Employee saveEmp(Employee emp) {
		repo.save(emp);
		return emp;
	}
	
	// Get Employee by Id
	public Optional<Employee> getEmp(Long id) {
		return repo.findById(id);
	}
	
	// Get All Employee
	public List<Employee> getAllEmp() {
		return repo.findAll();
	}
	
	// Delete by Id
	public void deleteEmp(Long id) {
		repo.delete(repo.getById(id));
	}
	
	// Update Employee
	public Employee updateEmp(Employee new_val) {
		Employee old_val = repo.getById(new_val.getEmp_id());
		
		old_val.setName(new_val.getName());
		old_val.setDept(new_val.getDept());
		old_val.setSalary(new_val.getSalary());
		old_val.setAge(new_val.getAge());
		
		repo.save(old_val);
		return old_val;
	}
}

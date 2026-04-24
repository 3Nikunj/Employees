package com.sample.Employees.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.Employees.models.Employee;
import com.sample.Employees.services.Emp_Service;

@RestController
@RequestMapping("/employee")
public class Emp_Controller {
	@Autowired
	private Emp_Service serv;
	
	@GetMapping("/all")
	public ResponseEntity<List<Employee>> getAllEMp(){
		return ResponseEntity.ok(serv.getAllEmp());
	}
	
	@PostMapping("/add")
	public void addEmp(@RequestBody Employee emp ) {
		serv.saveEmp(emp);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Employee>> getEmp(@PathVariable Long id) {
		return ResponseEntity.ok(serv.getEmp(id));
	}
	
	@PutMapping("/update")
	public Employee updateEmp (@RequestBody Employee emp) {
		return serv.updateEmp(emp);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteEmp(@PathVariable Long id) {
		serv.deleteEmp(id);
	}
}

package com.sample.Employees.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sample.Employees.models.Employee;
 
public interface Repository extends JpaRepository<Employee, Long> {

}

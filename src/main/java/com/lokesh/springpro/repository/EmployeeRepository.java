package com.lokesh.springpro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lokesh.springpro.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}

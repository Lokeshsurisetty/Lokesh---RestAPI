package com.lokesh.springpro.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lokesh.springpro.model.Employee;
import com.lokesh.springpro.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
//@GetMapping("/greet")
//	public String greeting()
//	{
//		return "Welcome to REST APIs";
//	
//	}

@Autowired
EmployeeService employeeService;
@PostMapping("/save")
public ResponseEntity<Employee> saveEmployee(@Valid @RequestBody Employee employee)
{
	Employee savedEmployee = employeeService.saveEmployeeData(employee);
	return ResponseEntity.status(HttpStatus.CREATED)
			.header("info", "Data Saved Successfully")
			.body(savedEmployee);
	
}

@GetMapping("/getall")
public ResponseEntity<List<Employee>> getEmployees()
{
	List<Employee> employees = employeeService.getAllEmployees();
	return ResponseEntity.status(HttpStatus.OK)
						 .header("info", "Data retrieved successfully")
						 .body(employees);
}

@GetMapping("/{id}")
public ResponseEntity<Employee> getById(@PathVariable("id") Long id){
	Employee employee = employeeService.getEmployeeById(id);
	return ResponseEntity.ok(employee);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteById(@PathVariable("id") Long id){
	employeeService.deleteEmpById(id);
	return ResponseEntity.noContent().build();
}

@PutMapping("/{id}")
public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id, @RequestBody Employee updateEmployeeDetails){
	Employee employee = employeeService.updateEmployeeById(id, updateEmployeeDetails);
	return ResponseEntity.status(HttpStatus.OK)
						 .header("info", "Data updated successfully")
						 .body(employee);
}

@PatchMapping("/{id}")
public ResponseEntity<Employee> partiallyUpdateEmployee(@PathVariable("id") Long id, @RequestBody Map<String, Object> updateEmployeeDetails){
	Employee employee = employeeService.partiallyUpdateEmployeeById(id, updateEmployeeDetails);
	return ResponseEntity.status(HttpStatus.OK)
						 .header("info", "Data partially updated successfully")
						 .body(employee);
}

@PostMapping("/bulk")
public ResponseEntity<List<Employee>> saveEmployees(@RequestBody List<Employee> empList ){
	List<Employee> employees = employeeService.saveEmpDetails(empList);
	return ResponseEntity.status(HttpStatus.OK)
						 .header("info", "Bulk Data saved successfully")
						 .body(employees);
}

@GetMapping("/count")
public ResponseEntity<Long> getEmpCount(){
	Long employeeDetailsCount = employeeService.getAllEmpCount();
	return ResponseEntity.status(HttpStatus.OK)
						 .header("info", "Data Retrieved successfully")
						 .body(employeeDetailsCount);
}

@DeleteMapping("/deleteAll")
public ResponseEntity<Void> deleteAll(){
	employeeService.deleteAllEmp();
	return ResponseEntity.noContent().build();
}

}



//@PatchMapping("/{id}")
//public ResponseEntity<Employee> partiallyUpdateEmployee(@PathVariable("id") Long id, @RequestBody Employee updateEmployeeDetails){
//	Employee employee = employeeService.partiallyUpdateEmployeeById(id, updateEmployeeDetails);
//	return ResponseEntity.status(HttpStatus.OK)
//						 .header("info", "Data partially updated successfully")
//						 .body(employee);
//	
//}


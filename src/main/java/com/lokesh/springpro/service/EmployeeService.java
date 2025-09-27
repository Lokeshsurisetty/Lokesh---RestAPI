package com.lokesh.springpro.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lokesh.springpro.exception.EmployeeNotFoundException;
import com.lokesh.springpro.exception.IllegalDeptException;
import com.lokesh.springpro.model.Employee;
import com.lokesh.springpro.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;
  
    
    //validation + normalization 
   private Employee validateAndNormalize(Employee employee) {
        // 1. Name normalization (First letter uppercase, rest lowercase)
        String name = employee.getName();
        if (name != null && !name.trim().isEmpty()) {
            name = name.trim();
            name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
            employee.setName(name);
        } else {
            throw new RuntimeException("Name cannot be null or empty");
        }

        // 2. Department validation + normalization
        String dept = employee.getDept();
        if (dept != null && !dept.trim().isEmpty()) {
            dept = dept.trim();

            if (dept.equalsIgnoreCase("HR")) {
                dept = "HR";
            } else if (dept.equalsIgnoreCase("Developer") || dept.equalsIgnoreCase("Dev")) {
                dept = "Developer";
            } else if (dept.equalsIgnoreCase("Tester") || dept.equalsIgnoreCase("Test")) {
                dept = "Tester";
            } else {
                throw new IllegalDeptException("Department " +dept + " not valid. Allowed: HR, Developer, Tester");
            }

            employee.setDept(dept);
        } else {
            throw new RuntimeException("Department cannot be null or empty");
        }

        // 3. Salary rules
        double salary = employee.getSalary();

        // Bonus if salary > 30000 (10%)
        if (salary > 30000) {
            salary = salary + (salary * 0.10);
        }

        // PF deduction 5%
        salary = salary - (salary * 0.05);

        // Tax deduction 30%
        salary = salary - (salary * 0.30);
        
        //set salary two decimals
        salary = Math.round(salary * 100.0) / 100.0;
        
        
        employee.setSalary(salary);

        // 4. Gender normalization
        String gender = employee.getGender();
        if (gender != null && !gender.trim().isEmpty()) {
            gender = gender.trim();

            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("M")) {
                employee.setGender("M");
            } else if (gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("F")) {
                employee.setGender("F");
            } else {
                throw new RuntimeException("Gender is not valid. Allowed: Male/Female or M/F");
            }
        } else {
            throw new RuntimeException("Gender cannot be null or empty");
        }
        return employee;
   }
   
   
  //save employee
        public Employee saveEmployeeData(Employee employee) {
           validateAndNormalize(employee);
        return employeeRepository.save(employee);
    }
    
    //get all 
	public List<Employee> getAllEmployees() {
		List<Employee> employees = employeeRepository.findAll();
		return employees;
	}
	
	//get by id
	public Employee getEmployeeById(Long id) {
		Optional<Employee> optionalEmp = employeeRepository.findById(id);
		return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("The emp id " + id + " Not Found"));
	}
	
	//delete by id
	public void deleteEmpById(Long id) {
	    if (employeeRepository.existsById(id)) {
	        employeeRepository.deleteById(id);
	    } else {
	        throw new EmployeeNotFoundException("Employee not found with id: " + id);
	    }
	}
	
	
	//put 
	public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		Employee existingEmployee = optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id : "+ id));
		
		//update existing emp details with new details
		existingEmployee.setName(updateEmployeeDetails.getName());
		existingEmployee.setDept(updateEmployeeDetails.getDept());
		existingEmployee.setGender(updateEmployeeDetails.getGender());
		existingEmployee.setSalary(updateEmployeeDetails.getSalary());
		
		validateAndNormalize(existingEmployee);
		
		
		//save the updated data 
		return employeeRepository.save(existingEmployee);
	}


	public Employee partiallyUpdateEmployeeById(Long id, Map<String, Object> updateEmployeeDetails) {
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		Employee existingEmployee = optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id : "+ id));
		updateEmployeeDetails.forEach((k,v) ->{
			switch(k)
			{
			case "name" : existingEmployee.setName((String)v);
			break;
			
			case "salary" : existingEmployee.setSalary((double)v);
			break;
			
			case "dept" : existingEmployee.setDept((String)v);
			break;
			
			case "gender" : existingEmployee.setGender((String)v);
			break;
			
			default : throw new IllegalArgumentException("Field " + k + " is not patchable");
			}
		});
		validateAndNormalize(existingEmployee);
		
		return employeeRepository.save(existingEmployee);
	}


	public List<Employee> saveEmpDetails(List<Employee> empList) {
		List<Employee> validatedEmployee = empList.stream()
												  .map(this:: validateAndNormalize)
												  .toList();
		return employeeRepository.saveAll(validatedEmployee);
	}


	public Long getAllEmpCount() {
		Long countAll = employeeRepository.count();
		return countAll;
	}


	public void deleteAllEmp() {
		employeeRepository.deleteAll();
	}
}
	
	//patch
//	public Employee partiallyUpdateEmployeeById(Long id, Employee updateEmployeeDetails) {
//		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
//		Employee existingEmployee = optionalEmployee.orElseThrow(() -> new RuntimeException("Employee not found with id"+ id));
//		
//		if(updateEmployeeDetails.getName() != null) {
//			existingEmployee.setName(updateEmployeeDetails.getName());
//		}
//		if(updateEmployeeDetails.getDept() != null) {
//			existingEmployee.setDept(updateEmployeeDetails.getDept());
//		}
//		if(updateEmployeeDetails.getGender() != null) {
//			existingEmployee.setGender(updateEmployeeDetails.getGender());
//		}
//		if(updateEmployeeDetails.getSalary() != 0) {
//			existingEmployee.setSalary(updateEmployeeDetails.getSalary());
//		}
//		
//		validateAndNormalize(existingEmployee);
//		
//		return employeeRepository.save(existingEmployee);
//	}


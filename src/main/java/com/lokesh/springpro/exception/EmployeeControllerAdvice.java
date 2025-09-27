package com.lokesh.springpro.exception;

import java.io.ObjectInputStream.GetField;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.lokesh.springpro.controller.EmployeeController;
import com.lokesh.springpro.model.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {

    private final EmployeeController employeeController;

    EmployeeControllerAdvice(EmployeeController employeeController) {
        this.employeeController = employeeController;
    }
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
							 .header("Error info", "Employee Not Found")
							 .body(apiErrorResponse);
	}
	
	@ExceptionHandler(IllegalDeptException.class)
	public ResponseEntity<APIErrorResponse> handleIllegal(IllegalDeptException ie){
		
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(ie.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header("Error info", "The Data is Illegal")
							 .body(apiErrorResponse);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map< String, String>> handleValidation(MethodArgumentNotValidException me){
		Map<String, String> errors = new HashMap<>();
		
		me.getBindingResult()
		  .getAllErrors()
		  .forEach(error ->{
			  String fieldName = ((FieldError)error).getField();
			  String message = error.getDefaultMessage();
			  errors.put(fieldName, message);
		  });
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header(" error info ", " validations are failed ")
							 .body(errors);
	}
}

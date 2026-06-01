package com.cdac.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import com.cdac.model.Employee;

import com.cdac.service.EmployeeService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	private EmployeeService empService;

	public EmployeeController(EmployeeService empService) {
		super();
		this.empService = empService;
	}
	
	@GetMapping("/welcome")
	public ResponseEntity<String> getWelcome(){
		return ResponseEntity.status(HttpStatus.CREATED)
				.header("Company", "CDAC")
				.body("Welcome to Leave management system");
	}
	
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployees(){
		return ResponseEntity.ok(empService.getAllEmployee());
	}
	
	@GetMapping("/{empId}")
	public ResponseEntity<Employee> getEmployeeById(@Min(value = 1, message = "Employee id must be positive") @PathVariable Long empId){
		return ResponseEntity.ok(empService.getEmployeeById(empId));
	}
	
	@PostMapping
	public ResponseEntity<Employee> saveEmployee(@Valid @RequestBody Employee employee){
		Employee saved = empService.saveEmployee(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	
	@DeleteMapping
	public ResponseEntity<String> deleteMovie(@RequestParam Long empId){
		
		Employee employee = empService.getEmployeeById(empId);
		if(employee != null) {
			empService.deleteEmployee(empId);
			return ResponseEntity.status(HttpStatus.OK).body("Employee deleted");
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
		
	}
	
	@PutMapping("/{empId}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long empId, @RequestBody Employee emp){
		return ResponseEntity.status(HttpStatus.OK).body(empService.updateEmployee(empId, emp));
	}
	
	@GetMapping("/page")
	public ResponseEntity<Page<Employee>> getEmployeesOverPage(@RequestParam int pageNo, 
			@RequestParam int pageSize){
		return  ResponseEntity.status(HttpStatus.OK)
				.body(empService.getEmployeeByPage(pageNo, pageSize));	
	}
	
	@GetMapping("/sort-page")
	public ResponseEntity<Page<Employee>> getEmployeesOverPageSorted(
	        @RequestParam(defaultValue = "0") int pageNo, 
	        @RequestParam(defaultValue = "10") int pageSize) {
	        
	    return ResponseEntity.ok(empService.getEmployeesSortedByNameDescAlongWithPaging(pageNo, pageSize)); 
	}
	

	@GetMapping("/search")
	public ResponseEntity<List<Employee>> getEmployeeByDepartment(@RequestParam String empDepartment){
		return  ResponseEntity.status(HttpStatus.OK)
				.body(empService.getEmployeeByDepartment(empDepartment));	
	}	
	
}

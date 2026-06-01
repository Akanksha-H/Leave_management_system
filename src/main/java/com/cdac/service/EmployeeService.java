package com.cdac.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.cdac.exceptions.DuplicateEmployeeException;
import com.cdac.exceptions.EmployeeNotFoundException;
import com.cdac.model.Employee;
import com.cdac.repository.EmployeeRepository;

@Service 
public class EmployeeService {
	
	private EmployeeRepository empRepo;
	
	@Autowired
	public EmployeeService(EmployeeRepository empRepo) {
		this.empRepo = empRepo;
	}
	
	public Employee saveEmployee(Employee emp) {
		Optional<Employee> existing = empRepo.findByEmpEmail(emp.getEmpEmail());
		
		if(existing.isPresent()) {
			throw new DuplicateEmployeeException("Employee with this email already exist.");
		}
		
		return empRepo.save(emp);
	}
	
	public List<Employee> getAllEmployee(){
		return empRepo.findAll();
	}
	
	public Employee getEmployeeById(Long empId) {
		return empRepo.findById(empId).orElseThrow(() ->
				new EmployeeNotFoundException("Employee with id " + empId + "does not exist"));
	}
	
	public List<Employee> getEmployeeByDepartment(String empDepartment) {
		return empRepo.findByEmpDepartment(empDepartment);
	}
	
	public long getEmployeeCount() {
		return empRepo.count();
	}
	
	public void deleteEmployee(Long empId){
		empRepo.deleteById(empId);
	}
	
	//paging
	public Page<Employee> getEmployeeByPage(int pageNo, int pageSize){
		Pageable page = PageRequest.of(pageNo, pageSize);
		return empRepo.findAll(page);
	}
	
	public List<Employee>  getEmployeeSortedByNameDesc(){
		return empRepo.findAll(
				Sort.by(Sort.Direction.DESC,"empName"));
	}
	
	public Page<Employee> getEmployeesSortedByNameDescAlongWithPaging(int pageNo, int pageSize){
		Pageable pageable = PageRequest.of(pageNo, pageSize,
				Sort.by("empName").descending());
		
		return empRepo.findAll(pageable);
		
	}
	
	public Employee updateEmployee(Long empId, Employee employee) {
		Employee existing = empRepo.findById(empId).orElseThrow(()->new RuntimeException("Employee not found!!!"));
		existing.setEmpName(employee.getEmpName());
		existing.setEmpEmail(employee.getEmpEmail());
		return empRepo.save(existing);
	}
	
	
}

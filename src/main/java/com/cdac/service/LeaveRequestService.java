package com.cdac.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdac.exceptions.EmployeeNotFoundException;
import com.cdac.model.Employee;
import com.cdac.model.LeaveRequest;
import com.cdac.repository.EmployeeRepository;
import com.cdac.repository.LeaveRequestRepository;

@Service
public class LeaveRequestService {

	private LeaveRequestRepository leaveRepo;
	
	private EmployeeRepository empRepo;

	@Autowired
	public LeaveRequestService(LeaveRequestRepository leaveRepo, EmployeeRepository empRepo) {
		this.leaveRepo = leaveRepo;
        this.empRepo = empRepo;
	}
	
	 public List<LeaveRequest> getAllLeaveRequests() {
	        return leaveRepo.findAll();
	    }
	 
	 public List<LeaveRequest> getLeaveHistoryByEmployeeId(Long empId) {
		    
		    if (!empRepo.existsById(empId)) {
		        throw new EmployeeNotFoundException("Employee with id " + empId + " not found.");
		    }
		    
		   
		    return leaveRepo.findByEmployee_EmpId(empId); 
		}
	 
	 public LeaveRequest applyForLeave(Long empId, LeaveRequest leaveRequest) {
		 Employee employee = empRepo.findById(empId).orElseThrow(() -> 
		 new EmployeeNotFoundException("Employee with id " + empId + " not found."));
		 
		 leaveRequest.setEmployee(employee);
		 
		 if (leaveRequest.getStatus() == null || leaveRequest.getStatus().isBlank()) {
	            leaveRequest.setStatus("PENDING");
	        }
		 
		 return leaveRepo.save(leaveRequest);
		 
	 }
	 
	 public LeaveRequest updateLeaveRequest(Long leaveId, String newStatus) {
		 LeaveRequest existingRequest = leaveRepo.findById(leaveId).orElseThrow(() ->
				 new RuntimeException("Leave reuqest with id " + leaveId + " not found."));
		 
		 existingRequest.setStatus(newStatus.toUpperCase());
		 
		 return leaveRepo.save(existingRequest);
		 
	 }
	
	
}

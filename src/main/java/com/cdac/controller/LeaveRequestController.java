package com.cdac.controller;

import java.util.List;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.model.LeaveRequest;
import com.cdac.service.LeaveRequestService;

@RestController
@RequestMapping("/leaves")
public class LeaveRequestController {

    private final LeaveRequestService leaveService;

    @Autowired
    public LeaveRequestController(LeaveRequestService leaveService) {
        this.leaveService = leaveService;
    }

    
    @PostMapping("/employee/{empId}")
    public ResponseEntity<LeaveRequest> applyForLeave(
            @PathVariable Long empId, 
            @Valid @RequestBody LeaveRequest leaveRequest) {
        LeaveRequest savedRequest = leaveService.applyForLeave(empId, leaveRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRequest);
    }

    
    @GetMapping
    public ResponseEntity<List<LeaveRequest>> getAllLeaveRequests() {
        return ResponseEntity.ok(leaveService.getAllLeaveRequests());
    }

  
    @GetMapping("/employee/{empId}")
    public ResponseEntity<List<LeaveRequest>> getLeaveHistoryByEmployee(@PathVariable Long empId) {
        return ResponseEntity.ok(leaveService.getLeaveHistoryByEmployeeId(empId));
    }

    
    @PutMapping("/{leaveId}/status")
    public ResponseEntity<LeaveRequest> updateLeaveStatus(
            @PathVariable Long leaveId, 
            @RequestParam String status) {
        LeaveRequest updatedRequest = leaveService.updateLeaveRequest(leaveId, status);
        return ResponseEntity.ok(updatedRequest);
    }
}

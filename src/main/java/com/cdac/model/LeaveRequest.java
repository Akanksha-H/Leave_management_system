package com.cdac.model;

import jakarta.persistence.Transient;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
public class LeaveRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long leaveId;
	
	
	@NotNull(message = "Leave start date is mandatory")
	@FutureOrPresent(message = "Leave start date should be present or future day")
	private LocalDate startDate;
	
	@NotNull(message = "Leave end date is mandatory")
	@FutureOrPresent(message = "Leave end date should be present or future day")
	private LocalDate endDate;
	
	@Transient // Tells Hibernate NOT to save this method as a column in MySQL
	@jakarta.validation.constraints.AssertTrue(message = "Leave end date cannot be before the start date")
	public boolean isValidDateRange() {
	    // If either date is missing, let @NotNull handles it to avoid NullPointerException
	    if (startDate == null || endDate == null) {
	        return true; 
	    }
	    // Returns true only if endDate is equal to or after startDate
	    return !endDate.isBefore(startDate);
	}
	
	@NotNull(message = "Leave reason is mandatory")
	private String reason;
	
	@NotNull(message = "Leave status is mandatory")
	private String status;
	
	@ManyToOne
	@JoinColumn(name = "employee_id", nullable = false)
	@JsonIgnoreProperties("leaveRequests")
	private Employee employee;
	 
	public LeaveRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	public LeaveRequest(Long leaveId,
			@NotNull(message = "Leave start date is mandatory") @FutureOrPresent(message = "Leave start date should be present or future day") LocalDate startDate,
			@NotNull(message = "Leave end date is mandatory") @FutureOrPresent(message = "Leave end date should be present or future day") LocalDate endDate,
			@NotNull(message = "Leave reason is mandatory") String reason,
			@NotNull(message = "Leave status is mandatory") String status) {
		super();
		this.leaveId = leaveId;
		this.startDate = startDate;
		this.endDate = endDate;
		this.reason = reason;
		this.status = status;
	}

	@Override
	public String toString() {
		return "LeaveRequest [leaveId=" + leaveId + ", startDate=" + startDate + ", endDate=" + endDate + ", reason="
				+ reason + ", status=" + status + "]";
	}

	public Long getLeaveId() {
		return leaveId;
	}

	public void setLeaveId(Long leaveId) {
		this.leaveId = leaveId;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	
}

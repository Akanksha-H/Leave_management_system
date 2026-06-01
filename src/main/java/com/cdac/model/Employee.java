package com.cdac.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long empId;
	
	

	@NotBlank(message = "Employee name cannot be blank")
    @Size(min = 3, message = "Employee name should be atleast 3 characters")
	private String empName;
	
	@NotBlank(message = "Employee email cannot be blank")
	@Pattern(
	        regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
	        message = "Email format must match standard conventions (e.g., user@domain.com)"
	    )
	private String empEmail;
	
	@NotBlank(message = "Employee department cannot be blank")
	@Pattern(
	        regexp = "^(IT|HR|Finance|Sales|Marketing)$", 
	        message = "Department must be one of the following: IT, HR, Finance, Sales, Marketing"
	    )
	private String empDepartment;
	
	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<LeaveRequest> leaveRequests;

	
	public Employee(Long empId,
			@NotBlank(message = "Employee name cannot be blank") @Size(min = 3, message = "Employee name should be atleast 3 characters") String empName,
			@NotBlank(message = "Employee email cannot be blank") String empEmail,
			@NotBlank(message = "Employee department cannot be blank") @Pattern(regexp = "^(IT|HR|Finance|Sales|Marketing)$", message = "Department must be one of the following: IT, HR, Finance, Sales, Marketing") String empDepartment,
			List<LeaveRequest> leaveRequests) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empEmail = empEmail;
		this.empDepartment = empDepartment;
		this.leaveRequests = leaveRequests;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empEmail=" + empEmail + ", empDepartment="
				+ empDepartment + "]";
	}

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpEmail() {
		return empEmail;
	}

	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}

	public String getEmpDepartment() {
		return empDepartment;
	}

	public void setEmpDepartment(String empDepartment) {
		this.empDepartment = empDepartment;
	}
	
	public List<LeaveRequest> getLeaveRequests() {
	    return leaveRequests;
	}

	public void setLeaveRequests(List<LeaveRequest> leaveRequests) {
	    this.leaveRequests = leaveRequests;
	}
}

package com.cdac;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.cdac.model.Employee;
import com.cdac.model.LeaveRequest;
import com.cdac.repository.EmployeeRepository;
import com.cdac.repository.LeaveRequestRepository;

@SpringBootApplication
public class LeaveManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(LeaveManagementSystemApplication.class, args);
    }

    @Bean
    public CommandLineRunner loadTestData(EmployeeRepository empRepo,  LeaveRequestRepository leaveRepo) {
        return args -> {
   
        	 leaveRepo.deleteAll();
             empRepo.deleteAll();
                
                Employee emp1 = new Employee(null, "Amit Sharma", "amit@cdac.com", "IT", null);
                Employee emp2 = new Employee(null, "Pooja Patel", "pooja@cdac.com", "HR", null);
                Employee emp3 = new Employee(null, "Rajesh Kumar", "rajesh@cdac.com", "Finance", null);
                Employee emp4 = new Employee(null, "Sneha Reddy", "sneha@cdac.com", "Sales", null);
                Employee emp5 = new Employee(null, "Vikram Singh", "vikram@cdac.com", "Marketing", null);
                Employee emp6 = new Employee(null, "Anjali Gupta", "anjali@cdac.com", "IT", null);
                Employee emp7 = new Employee(null, "Deepak Verma", "deepak@cdac.com", "HR", null);
                Employee emp8 = new Employee(null, "Kiran Nair", "kiran@cdac.com", "Finance", null);
                Employee emp9 = new Employee(null, "Rohan Das", "rohan@cdac.com", "Sales", null);
                Employee emp10 = new Employee(null, "Meera Joshi", "meera@cdac.com", "Marketing", null);
                
                empRepo.save(emp1);
                empRepo.save(emp2);
                empRepo.save(emp3);
                empRepo.save(emp4);
                empRepo.save(emp5);
                empRepo.save(emp6);
                empRepo.save(emp7);
                empRepo.save(emp8);
                empRepo.save(emp9);
                empRepo.save(emp10);
                
                System.out.println(">>> Successfully initialized 10 Employee profiles in MySQL!");
                
                LeaveRequest leave1 = new LeaveRequest(null, 
                        java.time.LocalDate.now().plusDays(2), 
                        java.time.LocalDate.now().plusDays(5), 
                        "Medical checkup", "APPROVED");
                    leave1.setEmployee(emp1); 
                
                
                LeaveRequest leave2 = new LeaveRequest(null, 
                        java.time.LocalDate.now().plusDays(10), 
                        java.time.LocalDate.now().plusDays(15), 
                        "Family wedding", "PENDING");
                    leave2.setEmployee(emp2); 

                    LeaveRequest leave3 = new LeaveRequest(null, 
                        java.time.LocalDate.now().plusDays(1), 
                        java.time.LocalDate.now().plusDays(2), 
                        "Personal emergency", "REJECTED");
                    leave3.setEmployee(emp1); 

                    LeaveRequest leave4 = new LeaveRequest(null, 
                        java.time.LocalDate.now().plusDays(7), 
                        java.time.LocalDate.now().plusDays(12), 
                        "Vacation trip", "PENDING");
                    leave4.setEmployee(emp6);
                    
                    leaveRepo.save(leave1);
                    leaveRepo.save(leave2);
                    leaveRepo.save(leave3);
                    leaveRepo.save(leave4);
                    
                    System.out.println(">>> Successfully initialized sample Leave Requests in MySQL!");
            
        };
    }
}

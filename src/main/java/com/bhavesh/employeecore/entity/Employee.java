package com.bhavesh.employeecore.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String firstName;

	private String lastName;

    private String email;

    private Double salary;
    
    private LocalDate joiningDate;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    // Default constructor
    public Employee() {

    }
        
    public Long getId() {
		return id;
	}

	public String getFirstName() {
  		return firstName;
  	}

  	public void setFirstName(String firstName) {
  		this.firstName = firstName;
  	}

  	public String getLastName() {
  		return lastName;
  	}

  	public void setLastName(String lastName) {
  		this.lastName = lastName;
  	}

  	public String getEmail() {
  		return email;
  	}

  	public void setEmail(String email) {
  		this.email = email;
  	}

  	public Double getSalary() {
  		return salary;
  	}

  	public void setSalary(Double salary) {
  		this.salary = salary;
  	}

  	public Department getDepartment() {
  		return department;
  	}

  	public void setDepartment(Department department) {
  		this.department = department;
  	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}
  	
}


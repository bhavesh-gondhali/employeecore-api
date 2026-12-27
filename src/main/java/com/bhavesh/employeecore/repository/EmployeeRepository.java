package com.bhavesh.employeecore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhavesh.employeecore.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Search employees by first name
    List<Employee> findByFirstName(String firstName);

    // Search employees by last name
    List<Employee> findByLastName(String lastName);

    // Search employees by email
    List<Employee> findByEmail(String email);
    
    // Search Employees by Salary Range
    List<Employee> findBySalaryBetween(Double minSalary, Double maxSalary);

    // Search employees earning more than a given salary
    List<Employee> findBySalaryGreaterThan(Double salary);

    // Search employees earning less than a given salary
    List<Employee> findBySalaryLessThan(Double salary);

    // Search employees by department name
    List<Employee> findByDepartment_Name(String departmentName);
    
    // Search Employees by Exact Salary
    List<Employee> findBySalary(Double salary);
    
    // Check whether employees exist in a department
    boolean existsByDepartment_Id(Long departmentId);
    
    // Check whether an email already exists
    boolean existsByEmail(String email);

    // Check whether an email belongs to another employee
    boolean existsByEmailAndIdNot(String email, Long id);
    
}

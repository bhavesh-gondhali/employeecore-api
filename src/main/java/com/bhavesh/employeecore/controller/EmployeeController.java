package com.bhavesh.employeecore.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bhavesh.employeecore.dto.EmployeeRequestDTO;
import com.bhavesh.employeecore.dto.EmployeeResponseDTO;
import com.bhavesh.employeecore.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Retrieve all employees with pagination and sorting
    @GetMapping
    public Page<EmployeeResponseDTO> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return employeeService.getAllEmployees(pageable);
    }

    // Retrieve employee by ID
    @GetMapping("/{id}")
    public EmployeeResponseDTO getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    // Create employee
    @PostMapping
    public EmployeeResponseDTO saveEmployee(
            @Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {

        return employeeService.saveEmployee(employeeRequestDTO);
    }

    // Update employee
    @PutMapping("/{id}")
    public EmployeeResponseDTO updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {

        return employeeService.updateEmployee(id, employeeRequestDTO);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }

    // Assign employee to department
    @PutMapping("/{employeeId}/department/{departmentId}")
    public EmployeeResponseDTO assignEmployeeToDepartment(
            @PathVariable Long employeeId,
            @PathVariable Long departmentId) {

        return employeeService.assignEmployeeToDepartment(employeeId, departmentId);
    }

    // Search employees by first name
    @GetMapping("/search/firstName/{firstName}")
    public List<EmployeeResponseDTO> searchByFirstName(@PathVariable String firstName) {
        return employeeService.searchByFirstName(firstName);
    }

    // Search employees by last name
    @GetMapping("/search/lastName/{lastName}")
    public List<EmployeeResponseDTO> searchByLastName(@PathVariable String lastName) {
        return employeeService.searchByLastName(lastName);
    }

    // Search employees by email
    @GetMapping("/search/email/{email}")
    public List<EmployeeResponseDTO> searchByEmail(@PathVariable String email) {
        return employeeService.searchByEmail(email);
    }

    // Search employees by department
    @GetMapping("/search/department/{departmentName}")
    public List<EmployeeResponseDTO> searchByDepartment(@PathVariable String departmentName) {
        return employeeService.searchByDepartment(departmentName);
    }

    // Search employees by exact salary
    @GetMapping("/search/salary/{salary}")
    public List<EmployeeResponseDTO> searchBySalary(@PathVariable Double salary) {
        return employeeService.searchBySalary(salary);
    }

    // Search employees by salary range
    @GetMapping("/search/salary-range")
    public List<EmployeeResponseDTO> searchBySalaryRange(
            @RequestParam Double minSalary,
            @RequestParam Double maxSalary) {

        return employeeService.searchBySalaryRange(minSalary, maxSalary);
    }

    // Search employees earning more than a given salary
    @GetMapping("/search/salary-greater-than")
    public List<EmployeeResponseDTO> searchEmployeesWithSalaryGreaterThan(
            @RequestParam Double salary) {

        return employeeService.searchEmployeesWithSalaryGreaterThan(salary);
    }
}

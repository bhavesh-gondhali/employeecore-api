package com.bhavesh.employeecore.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bhavesh.employeecore.dto.DepartmentResponseDTO;
import com.bhavesh.employeecore.dto.EmployeeRequestDTO;
import com.bhavesh.employeecore.dto.EmployeeResponseDTO;
import com.bhavesh.employeecore.entity.Department;
import com.bhavesh.employeecore.entity.Employee;
import com.bhavesh.employeecore.exception.BadRequestException;
import com.bhavesh.employeecore.exception.ResourceNotFoundException;
import com.bhavesh.employeecore.repository.DepartmentRepository;
import com.bhavesh.employeecore.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository,
            ModelMapper modelMapper) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    // DTO-to-Entity conversion
    private Employee convertToEntity(EmployeeRequestDTO employeeRequestDTO) {

        Employee employee = modelMapper.map(employeeRequestDTO, Employee.class);

        Department department = departmentRepository.findById(employeeRequestDTO.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + employeeRequestDTO.getDepartmentId()));

        employee.setDepartment(department);

        return employee;
    }

    // Entity-to-DTO conversion
    private EmployeeResponseDTO convertToResponseDTO(Employee employee) {

        EmployeeResponseDTO employeeResponseDTO =
                modelMapper.map(employee, EmployeeResponseDTO.class);

        if (employee.getDepartment() != null) {

            DepartmentResponseDTO departmentResponseDTO =
                    modelMapper.map(employee.getDepartment(), DepartmentResponseDTO.class);

            employeeResponseDTO.setDepartment(departmentResponseDTO);
        }

        return employeeResponseDTO;
    }

    // Retrieve all employees
    public List<EmployeeResponseDTO> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Retrieve all employees with pagination and sorting
    public Page<EmployeeResponseDTO> getAllEmployees(Pageable pageable) {

        Page<Employee> employees = employeeRepository.findAll(pageable);

        return employees.map(this::convertToResponseDTO);
    }

    // Retrieve employee by ID
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        return convertToResponseDTO(employee);
    }

    // Create employee
    public EmployeeResponseDTO saveEmployee(
            EmployeeRequestDTO employeeRequestDTO) {

        // Check whether email already exists
        if (employeeRepository.existsByEmail(employeeRequestDTO.getEmail())) {
            throw new BadRequestException(
                    "Employee already exists with email: "
                            + employeeRequestDTO.getEmail());
        }

        Employee employee = convertToEntity(employeeRequestDTO);

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(savedEmployee);
    }
    


    // Update employee
    public EmployeeResponseDTO updateEmployee(
            Long id, EmployeeRequestDTO employeeRequestDTO) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        // Check whether another employee is using this email
        if (employeeRepository.existsByEmailAndIdNot(
                employeeRequestDTO.getEmail(), id)) {

            throw new BadRequestException(
                    "Email is already used by another employee: "
                            + employeeRequestDTO.getEmail());
        }

        Employee updatedEmployee = convertToEntity(employeeRequestDTO);

        existingEmployee.setFirstName(updatedEmployee.getFirstName());
        existingEmployee.setLastName(updatedEmployee.getLastName());
        existingEmployee.setEmail(updatedEmployee.getEmail());
        existingEmployee.setSalary(updatedEmployee.getSalary());
        existingEmployee.setJoiningDate(updatedEmployee.getJoiningDate());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());

        Employee savedEmployee = employeeRepository.save(existingEmployee);

        return convertToResponseDTO(savedEmployee);
    }

    // Delete employee
    public void deleteEmployee(Long id) {

        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with ID: " + id);
        }

        employeeRepository.deleteById(id);
    }

    // Assign employee to department
    public EmployeeResponseDTO assignEmployeeToDepartment(
            Long employeeId, Long departmentId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + employeeId));

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + departmentId));

        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(savedEmployee);
    }

    // Search employees by first name
    public List<EmployeeResponseDTO> searchByFirstName(String firstName) {

        List<Employee> employees = employeeRepository.findByFirstName(firstName);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Search employees by last name
    public List<EmployeeResponseDTO> searchByLastName(String lastName) {

        List<Employee> employees = employeeRepository.findByLastName(lastName);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Search employees by email
    public List<EmployeeResponseDTO> searchByEmail(String email) {

        List<Employee> employees = employeeRepository.findByEmail(email);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Search employees by department
    public List<EmployeeResponseDTO> searchByDepartment(String departmentName) {

        List<Employee> employees = employeeRepository.findByDepartment_Name(departmentName);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Search employees by exact salary
    public List<EmployeeResponseDTO> searchBySalary(Double salary) {

        List<Employee> employees = employeeRepository.findBySalary(salary);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Search employees by salary range
    public List<EmployeeResponseDTO> searchBySalaryRange(Double minSalary, Double maxSalary) {

        List<Employee> employees = employeeRepository.findBySalaryBetween(minSalary, maxSalary);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Search employees earning more than a given salary
    public List<EmployeeResponseDTO> searchEmployeesWithSalaryGreaterThan(Double salary) {

        List<Employee> employees = employeeRepository.findBySalaryGreaterThan(salary);

        return employees.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }
}

package com.bhavesh.employeecore.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.bhavesh.employeecore.dto.DepartmentRequestDTO;
import com.bhavesh.employeecore.dto.DepartmentResponseDTO;
import com.bhavesh.employeecore.entity.Department;
import com.bhavesh.employeecore.exception.BadRequestException;
import com.bhavesh.employeecore.exception.ResourceNotFoundException;
import com.bhavesh.employeecore.repository.DepartmentRepository;
import com.bhavesh.employeecore.repository.EmployeeRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public DepartmentService(
            DepartmentRepository departmentRepository,
            EmployeeRepository employeeRepository,
            ModelMapper modelMapper) {

        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    // Entity-to-DTO conversion
    private DepartmentResponseDTO convertToResponseDTO(Department department) {

        return modelMapper.map(department, DepartmentResponseDTO.class);
    }

    // DTO-to-Entity conversion
    private Department convertToEntity(DepartmentRequestDTO departmentRequestDTO) {

        return modelMapper.map(departmentRequestDTO, Department.class);
    }

    // Retrieve all departments
    public List<DepartmentResponseDTO> getAllDepartments() {

        List<Department> departments = departmentRepository.findAll();

        return departments.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Retrieve department by ID
    public DepartmentResponseDTO getDepartmentById(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));

        return convertToResponseDTO(department);
    }

    // Create department
    public DepartmentResponseDTO saveDepartment(DepartmentRequestDTO departmentRequestDTO) {

        Department department = convertToEntity(departmentRequestDTO);

        Department savedDepartment = departmentRepository.save(department);

        return convertToResponseDTO(savedDepartment);
    }

    // Update department
    public DepartmentResponseDTO updateDepartment(
            Long id, DepartmentRequestDTO departmentRequestDTO) {

        Department existingDepartment = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));

        Department updatedDepartment = convertToEntity(departmentRequestDTO);

        existingDepartment.setName(updatedDepartment.getName());
        existingDepartment.setDescription(updatedDepartment.getDescription());

        Department savedDepartment = departmentRepository.save(existingDepartment);

        return convertToResponseDTO(savedDepartment);
    }

    // Delete department
    public void deleteDepartment(Long id) {

        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Department not found with ID: " + id);
        }

        if (employeeRepository.existsByDepartment_Id(id)) {
            throw new BadRequestException(
                    "Cannot delete department because employees are assigned to it.");
        }

        departmentRepository.deleteById(id);
    }
}

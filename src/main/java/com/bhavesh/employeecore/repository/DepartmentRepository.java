package com.bhavesh.employeecore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhavesh.employeecore.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{

	// Search department by name
    Department findByName(String name);
    
}

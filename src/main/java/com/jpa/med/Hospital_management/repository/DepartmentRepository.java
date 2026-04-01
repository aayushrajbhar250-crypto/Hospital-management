package com.jpa.med.Hospital_management.repository;

import com.jpa.med.Hospital_management.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}

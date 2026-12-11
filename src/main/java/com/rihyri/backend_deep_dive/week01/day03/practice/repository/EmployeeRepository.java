package com.rihyri.backend_deep_dive.week01.day03.practice.repository;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findAllByDepartmentId(Long id);
}

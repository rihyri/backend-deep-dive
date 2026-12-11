package com.rihyri.backend_deep_dive.week01.day03.practice.dto;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Department;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Employee;
import lombok.Getter;

import java.util.List;

@Getter
public class DepartmentDto {

    private final Long departmentId;

    private final String departmentName;

    private final List<EmployeeDto> employees;

    public DepartmentDto(long departmentId, String departmentName, List<EmployeeDto> employees) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.employees = employees;
    }

    public static DepartmentDto from(Department department) {
        List<EmployeeDto> employeeDtos = department.getEmployees().stream()
                .map(EmployeeDto::from)
                .toList();

        return new DepartmentDto(department.getId(), department.getTeam(), employeeDtos);
    }
}

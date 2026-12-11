package com.rihyri.backend_deep_dive.week01.day03.practice.dto;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Employee;
import lombok.Getter;

@Getter
public class EmployeeDto {

    private final Long id;

    private final String name;

    private final String email;

    public EmployeeDto (Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public static EmployeeDto from(Employee employee) {
        return new EmployeeDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail()
        );
    }
}

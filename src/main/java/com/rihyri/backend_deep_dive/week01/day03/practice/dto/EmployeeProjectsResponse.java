package com.rihyri.backend_deep_dive.week01.day03.practice.dto;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Employee;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.ProjectMember;
import lombok.Getter;
import java.util.List;

@Getter
public class EmployeeProjectsResponse {

    private final Long employeeId;

    private final String name;

    private final List<ParticipatingProjectDto> projects;

    public EmployeeProjectsResponse(Long employeeId, String name, List<ParticipatingProjectDto> projects) {
        this.employeeId = employeeId;
        this.name = name;
        this.projects = projects;
    }

    public static EmployeeProjectsResponse of(Employee employee, List<ProjectMember> projectMembers) {
        List<ParticipatingProjectDto> projects = projectMembers.stream()
                .map(ParticipatingProjectDto::from)
                .toList();
        return new EmployeeProjectsResponse(employee.getId(), employee.getName(), projects);
    }
}

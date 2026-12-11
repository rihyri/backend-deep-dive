package com.rihyri.backend_deep_dive.week01.day03.practice.service;

import com.rihyri.backend_deep_dive.week01.day03.practice.dto.EmployeeProjectsResponse;
import com.rihyri.backend_deep_dive.week01.day03.practice.dto.ProjectMemberDto;
import com.rihyri.backend_deep_dive.week01.day03.practice.dto.ProjectMembersResponse;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Employee;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Project;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.ProjectMember;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Role;
import com.rihyri.backend_deep_dive.week01.day03.practice.repository.EmployeeRepository;
import com.rihyri.backend_deep_dive.week01.day03.practice.repository.ProjectMemberRepository;
import com.rihyri.backend_deep_dive.week01.day03.practice.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectMemberService {

    private final ProjectMemberRepository projectMemberRepository;
    private final ProjectRepository projectRepository;
    private final EmployeeRepository employeeRepository;

    @Transactional
    public void save(Long projectId, ProjectMemberDto projectMemberDto) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "id와 일치하는 프로젝트를 찾을 수 없습니다."
                ));

        Employee employee = employeeRepository.findById(projectMemberDto.getEmployeeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "id와 일치하는 직원을 찾을 수 없습니다."
                ));

        ProjectMember projectMember = new ProjectMember(
                employee,
                project,
                Role.valueOf(projectMemberDto.getRole())
        );

        projectMemberRepository.save(projectMember);
    }

    // 프로젝트 참여 직원 조회
    public ProjectMembersResponse findAllByProjectId(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "id와 일치하는 프로젝트를 찾을 수 없습니다."));

        List<ProjectMember> projectMembers = projectMemberRepository.findAllWithEmployeeByProjectId(projectId);

        return ProjectMembersResponse.of(project, projectMembers);
    }

    // 직원의 참여 프로젝트 조회
    public EmployeeProjectsResponse findAllByEmployeeId(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "id와 일치하는 직원을 찾을 수 없습니다."));

        List<ProjectMember> projectMembers = projectMemberRepository.findAllWithProjectByEmployeeId(employeeId);

        return EmployeeProjectsResponse.of(employee, projectMembers);
    }
}

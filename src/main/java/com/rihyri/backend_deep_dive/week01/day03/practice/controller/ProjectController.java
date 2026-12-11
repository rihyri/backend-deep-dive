package com.rihyri.backend_deep_dive.week01.day03.practice.controller;

import com.rihyri.backend_deep_dive.week01.day03.practice.dto.DepartmentDto;
import com.rihyri.backend_deep_dive.week01.day03.practice.dto.EmployeeProjectsResponse;
import com.rihyri.backend_deep_dive.week01.day03.practice.dto.ProjectMemberDto;
import com.rihyri.backend_deep_dive.week01.day03.practice.dto.ProjectMembersResponse;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Department;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.ProjectMember;
import com.rihyri.backend_deep_dive.week01.day03.practice.repository.ProjectMemberRepository;
import com.rihyri.backend_deep_dive.week01.day03.practice.service.DepartmentService;
import com.rihyri.backend_deep_dive.week01.day03.practice.service.ProjectMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProjectController {

    private final DepartmentService departmentService;
    private final ProjectMemberService projectMemberService;
    private final ProjectMemberRepository projectMemberRepository;

    // 부서 소속 직원 조회
    @GetMapping("/departments/{id}/employees")
    public DepartmentDto searchEmployee(@PathVariable Long id) {
        return departmentService.findByDepartmentId(id);
    }

    // 직원의 프로젝트 참여 등록
    @PostMapping("/projects/{id}/members")
    public void registerProjectMember(@PathVariable Long id, @RequestBody @Valid ProjectMemberDto projectMemberDto) {
        projectMemberService.save(id, projectMemberDto);
    }

    // 프로젝트 참여 직원 조회
    @GetMapping("/projects/{id}/members")
    public ProjectMembersResponse findEmployeeByProjectId(@PathVariable Long id) {
        return projectMemberService.findAllByProjectId(id);
    }

    // 직원의 참여 프로젝트 조회
    @GetMapping("/employees/{id}/projects")
    public EmployeeProjectsResponse findProjectByEmployeeId(@PathVariable Long id) {
        return projectMemberService.findAllByEmployeeId(id);
    }
}

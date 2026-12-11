package com.rihyri.backend_deep_dive.week01.day03.practice.repository;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {

    @Query("select pm from ProjectMember pm join fetch pm.employee where pm.project.id = :projectId")
    List<ProjectMember> findAllWithEmployeeByProjectId(@Param("projectId") Long projectId);

    @Query("select pm from ProjectMember pm join fetch pm.project where pm.employee.id = :employeeId")
    List<ProjectMember> findAllWithProjectByEmployeeId(@Param("employeeId") Long employeeId);
}

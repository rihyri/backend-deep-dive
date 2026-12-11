package com.rihyri.backend_deep_dive.week01.day03.practice.repository;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {

    List<ProjectMember> findAllByProjectId(Long id);

    List<ProjectMember> findAllByEmployeeId(Long id);
}

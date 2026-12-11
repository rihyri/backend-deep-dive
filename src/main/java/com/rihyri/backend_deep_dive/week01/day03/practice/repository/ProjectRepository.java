package com.rihyri.backend_deep_dive.week01.day03.practice.repository;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}

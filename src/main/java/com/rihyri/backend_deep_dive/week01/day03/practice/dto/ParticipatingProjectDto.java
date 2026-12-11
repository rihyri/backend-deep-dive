package com.rihyri.backend_deep_dive.week01.day03.practice.dto;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.ProjectMember;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Role;
import lombok.Getter;

@Getter
public class ParticipatingProjectDto {

    private final Long projectId;

    private final String projectName;

    private final Role role;

    public ParticipatingProjectDto(Long projectId, String projectName, Role role) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.role = role;
    }

    public static ParticipatingProjectDto from(ProjectMember pm) {
        return new ParticipatingProjectDto(
                pm.getProject().getId(),
                pm.getProject().getTitle(),
                pm.getRole()
        );
    }
}

package com.rihyri.backend_deep_dive.week01.day03.practice.dto;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Project;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.ProjectMember;
import lombok.Getter;
import java.util.List;

@Getter
public class ProjectMembersResponse {

    private final Long projectId;
    private final String projectName;
    private final List<MemberDto> members;

    public ProjectMembersResponse(Long projectId, String projectName, List<MemberDto> members) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.members = members;
    }

    public static ProjectMembersResponse of(Project project, List<ProjectMember> projectMembers) {
        List<MemberDto> members = projectMembers.stream()
                .map(MemberDto::from)
                .toList();
        return new ProjectMembersResponse(project.getId(), project.getTitle(), members);
    }
}

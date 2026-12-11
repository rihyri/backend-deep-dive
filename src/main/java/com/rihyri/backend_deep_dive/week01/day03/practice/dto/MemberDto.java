package com.rihyri.backend_deep_dive.week01.day03.practice.dto;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.ProjectMember;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Role;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class MemberDto {

    private final Long employeeId;
    private final String name;
    private final Role role;
    private final LocalDate joinedAt;

    public MemberDto(Long employeeId, String name, Role role, LocalDate joinedAt) {
        this.employeeId = employeeId;
        this.name = name;
        this.role = role;
        this.joinedAt= joinedAt;
    }

    public static MemberDto from (ProjectMember pm) {
        return new MemberDto(
                pm.getEmployee().getId(),
                pm.getEmployee().getName(),
                pm.getRole(),
                pm.getCreatedAt().toLocalDate()
        );
    }
}

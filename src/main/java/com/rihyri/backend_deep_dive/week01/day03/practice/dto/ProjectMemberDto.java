package com.rihyri.backend_deep_dive.week01.day03.practice.dto;

import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Role;
import jakarta.persistence.EnumType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class ProjectMemberDto {

    @NotNull(message = "유저 ID는 필수입니다.")
    private final Long employeeId;

    @NotBlank(message = "유저 역할은 필수입니다.")
    private final String role;

    ProjectMemberDto (Long employeeId, String role) {
        this.employeeId = employeeId;
        this.role = role;
    }
}

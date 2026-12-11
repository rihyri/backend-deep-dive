package com.rihyri.backend_deep_dive.week01.day03.practice.service;

import com.rihyri.backend_deep_dive.week01.day03.practice.dto.DepartmentDto;
import com.rihyri.backend_deep_dive.week01.day03.practice.entity.Department;
import com.rihyri.backend_deep_dive.week01.day03.practice.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentDto findByDepartmentId(long departmentId) {
        Department department = departmentRepository.findById(departmentId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "ID와 일치하는 부서를 찾을 수 없습니다.")
        );

        return DepartmentDto.from(department);
    }
}

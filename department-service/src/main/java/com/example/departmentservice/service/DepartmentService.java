package com.example.departmentservice.service;

import com.example.departmentservice.dto.DepartmentDto;

public interface DepartmentService {
    //service to register new department
    DepartmentDto saveDepartment(DepartmentDto departmentDto);

    //service to get department information by department code
    DepartmentDto getDepartmentByDepartmentCode(String departmentCode);
}

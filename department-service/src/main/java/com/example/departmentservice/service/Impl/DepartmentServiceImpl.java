package com.example.departmentservice.service.Impl;

import com.example.departmentservice.dto.DepartmentDto;
import com.example.departmentservice.entity.Department;
import com.example.departmentservice.exceptions.ResourceNotFoundException;
import com.example.departmentservice.repository.DepartmentRepository;
import com.example.departmentservice.service.DepartmentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    private ModelMapper modelMapper;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    //service to register new department
    @Override
    public DepartmentDto saveDepartment(DepartmentDto departmentDto) {

        //convert Department dto to jpa entity
        Department department = modelMapper.map(departmentDto,Department.class);

        Department savedDepartment = departmentRepository.save(department);

        //convert jpa into dto
        DepartmentDto savedDepartmentDto = modelMapper.map(department, DepartmentDto.class);
        return savedDepartmentDto;
    }

    //service to get department information by department code
    @Override
    public DepartmentDto getDepartmentByDepartmentCode(String departmentCode) {
        Optional<Department> departmentByCode = Optional.ofNullable(Optional.ofNullable(departmentRepository.findByDepartmentCode(departmentCode)).orElseThrow(
                () -> new ResourceNotFoundException("Department", "Id", departmentCode)
        ));
        Department department = departmentByCode.get();

        return modelMapper.map(department, DepartmentDto.class);
    }


}

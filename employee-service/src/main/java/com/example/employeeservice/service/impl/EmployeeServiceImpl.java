package com.example.employeeservice.service.impl;

import com.example.employeeservice.dto.APIResponseDto;
import com.example.employeeservice.dto.DepartmentDto;
import com.example.employeeservice.dto.EmployeeDto;
import com.example.employeeservice.entity.Employee;
import com.example.employeeservice.exceptions.ResourceNotFoundException;
import com.example.employeeservice.repository.EmployeeRepository;
import com.example.employeeservice.service.APIClient;
import com.example.employeeservice.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

//    private RestTemplate restTemplate;

//    private WebClient webClient;

    private APIClient apiClient;

    private ModelMapper modelMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, APIClient apiClient, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.apiClient = apiClient;
        this.modelMapper = modelMapper;
    }

    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {

        //using employee mapper class
//        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);

//        using model mapper library
        Employee employee = modelMapper.map(employeeDto,Employee.class);

        Employee saveEmployee= employeeRepository.save(employee);

        //using employee mapper class
//        EmployeeDto savedEmployee = EmployeeMapper.mapToEmployeeDto(employee);

//        using model mapper library
        EmployeeDto savedEmployee = modelMapper.map(employee, EmployeeDto.class);

        return savedEmployee;
    }

    @Override
    public APIResponseDto getEmployeeById(Long employeeId) {

        Employee employeeById = employeeRepository.findById(employeeId).orElseThrow(
                ()->new ResourceNotFoundException("Employee","Id",employeeId)
        );
//for rest template
//        ResponseEntity<DepartmentDto> responseEntity = restTemplate.getForEntity("http://localhost:8080/api/departments/department/"+employeeById.getDepartmentCode(),DepartmentDto.class);
        //get records of employees by ID(not used in microservice)
//        Employee employee = employeeById.get();

//        required when rest-template is in use
//        DepartmentDto departmentDto = responseEntity.getBody();

        //use of web-client
//        DepartmentDto departmentDto = webClient.get()
//                .uri("http://localhost:8080/api/departments/department/"+employeeById.getDepartmentCode())
//                .retrieve()
//                .bodyToMono(DepartmentDto.class)
//                .block();

        DepartmentDto departmentDto = apiClient.getDepartment(employeeById.getDepartmentCode());

        EmployeeDto employeeDto = modelMapper.map(employeeById,EmployeeDto.class);

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setEmployee(employeeDto);
        apiResponseDto.setDepartment(departmentDto);

        return apiResponseDto;
    }


}

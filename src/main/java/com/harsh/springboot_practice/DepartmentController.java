package com.harsh.springboot_practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {

    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping("/department")
    public Department createDepartment(@RequestBody Department department){
        return departmentRepository.save(department);
    }

    @PostMapping("/department/{deptId}/employee")
    public Employee addEmployee(@PathVariable Integer deptId,@RequestBody Employee employee){
        Department dept = departmentRepository.findById(deptId).orElse(null);
        employee.setDepartment(dept);
        return employeeRepository.save(employee);
    }

    @GetMapping("/department/{deptId}/employees")
    public List<Employee> getEmployees(@PathVariable Integer deptId){
       Department department = departmentRepository.findById(deptId).orElse(null);
       return department.getEmployees();
    }
}

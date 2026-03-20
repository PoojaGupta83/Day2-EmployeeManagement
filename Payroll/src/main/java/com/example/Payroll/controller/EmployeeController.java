package com.example.Payroll.controller;

import com.example.Payroll.Employee;
import com.example.Payroll.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
 class EmployeeController {

    private final EmployeeRepository employeeRepository;
    EmployeeController(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    @GetMapping("/employees")
    List<Employee> all(){
        return employeeRepository.findAll();
    }

    @PostMapping("/employees")
    Employee newEmployee(@RequestBody Employee employee){
        return employeeRepository.save(employee);
    }

//    @GetMapping("/employees/{id}")
//    Employee one(@PathVariable Long id){
//        return employeeRepository.findById(id).orElseThrow(()->new EmployeenotFoundException(id));
//
//    }




}

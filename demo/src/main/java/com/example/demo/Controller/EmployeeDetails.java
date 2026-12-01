package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class EmployeeDetails {
    @GetMapping("/employee{id}")
    public String employeeDetails(@PathVariable int id, 
    @RequestParam String department){
        return "Employee id:" + id + "Department:" + department;
    }
}

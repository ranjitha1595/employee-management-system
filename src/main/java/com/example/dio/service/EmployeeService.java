package com.example.dio.service;

import com.example.dio.controller.EmployeeController;
import com.example.dio.model.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee saveEmployee(Employee employee);

    void deleteEmployee(Long id);

}

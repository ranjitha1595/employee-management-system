package com.example.dio.service.impl;

import com.example.dio.model.Employee;
import com.example.dio.repository.EmployeeRepository;
import com.example.dio.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private final EmployeeRepository repository;

    @Override
    public List<Employee> getAllEmployees(){
        return repository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id){
        return repository.findById(id).orElse(null);
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
       repository.deleteById(id);
    }

}

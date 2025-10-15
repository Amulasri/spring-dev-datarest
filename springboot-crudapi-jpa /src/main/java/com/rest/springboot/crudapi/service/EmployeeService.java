package com.rest.springboot.crudapi.service;

import com.rest.springboot.crudapi.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    List<Employee> findAll();

    Employee findById(int theId);

    Employee save(Employee employee);

    void deleteById(int id);
}

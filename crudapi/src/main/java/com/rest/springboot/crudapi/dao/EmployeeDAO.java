package com.rest.springboot.crudapi.dao;

import com.rest.springboot.crudapi.model.Employee;

import java.util.List;

public interface EmployeeDAO {
    List<Employee> findAll();

    Employee findById(int theId);

    Employee save(Employee employee);

    void deleteById(int id);

}

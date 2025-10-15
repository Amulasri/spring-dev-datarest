package com.rest.springboot.crudapi.dao;

import com.rest.springboot.crudapi.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    //that its -- no need to write any code
}
